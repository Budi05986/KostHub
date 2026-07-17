package kosthub2.classkos; // Sesuaikan dengan nama package kamu!

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import kosthub2.classkos.KoneksiDB; // Sesuaikan lokasi KoneksiDB kamu

public class Pemesanan {

    // Method ini menggunakan 'throws Exception' agar error bisa dilempar ke form (layar)
    public void simpanPesananBaru(int idUser, String idKamarAsli, String checkIn, String checkOut) throws Exception {
        Connection conn = KoneksiDB.getConnection();

        try {
            conn.setAutoCommit(false); // Mulai Transaksi (kunci keamanan)

            // 1. Simpan ke tabel bookings
            String sqlB = "INSERT INTO bookings (user_id, check_in_date, check_out_date, status) VALUES (?, ?, ?, 'pending')";
            PreparedStatement pstB = conn.prepareStatement(sqlB, Statement.RETURN_GENERATED_KEYS);
            pstB.setInt(1, idUser);
            pstB.setString(2, checkIn);
            pstB.setString(3, checkOut);
            pstB.executeUpdate();

            // Ambil ID Booking yang baru dibuat
            ResultSet rs = pstB.getGeneratedKeys();
            int idBaru = 0;
            if (rs.next()) {
                idBaru = rs.getInt(1);
            }

            // 2. Simpan ke tabel booking_rooms
            String sqlBR = "INSERT INTO booking_rooms (booking_id, room_id) VALUES (?, ?)";
            PreparedStatement pstBR = conn.prepareStatement(sqlBR);
            pstBR.setInt(1, idBaru);
            pstBR.setString(2, idKamarAsli);
            pstBR.executeUpdate();

            // 3. Update status kamar
            String sqlK = "UPDATE kamar SET status = 'dipesan' WHERE id_kamar = ?";
            PreparedStatement pstK = conn.prepareStatement(sqlK);
            pstK.setString(1, idKamarAsli);
            pstK.executeUpdate();

            // 4. Jika semua sukses, simpan permanen
            conn.commit();

        } catch (Exception e) {
            conn.rollback(); // Jika di tengah jalan ada error, batalkan semua insert!
            throw new Exception("Gagal menyimpan ke database: " + e.getMessage()); // Lempar error ke layar
        } finally {
            conn.setAutoCommit(true); // Kembalikan ke pengaturan default
        }
    }

    public java.sql.ResultSet getDetailKamar(String noKamar) throws Exception {
        java.sql.Connection conn = kosthub2.classkos.KoneksiDB.getConnection();
        String sql = "SELECT * FROM kamar WHERE nomor_kamar = ?";
        java.sql.PreparedStatement pst = conn.prepareStatement(sql);
        pst.setString(1, noKamar);
        return pst.executeQuery();
    }

    // Method untuk menyimpan data pembayaran dan mengubah status booking
    public void simpanBayar(String idBooking, String totalHarga, String namaFile) throws Exception {
        java.sql.Connection conn = KoneksiDB.getConnection();

        try {
            conn.setAutoCommit(false); // Mulai transaksi keamanan

            // 1. Bersihkan tulisan "Rp " dan titik dari totalHarga (agar aman saat masuk ke DB berupa angka)
            String hargaBersih = totalHarga.replace("Rp ", "").replace(".", "").trim();

            // 2. Insert data ke tabel payments
            // Asumsi kolom tabelmu: booking_id, amount, payment_date, receipt
            String sqlPayment = "INSERT INTO payments (booking_id, amount, payment_date, receipt) VALUES (?, ?, CURDATE(), ?)";
            java.sql.PreparedStatement pstPay = conn.prepareStatement(sqlPayment);
            pstPay.setString(1, idBooking);
            pstPay.setString(2, hargaBersih);
            pstPay.setString(3, namaFile);
            pstPay.executeUpdate();

            // 3. Update status pesanan di tabel bookings menjadi 'waiting' (Menunggu konfirmasi)
            String sqlUpdate = "UPDATE bookings SET status = 'waiting' WHERE Bookings_id = ?";
            java.sql.PreparedStatement pstUpdate = conn.prepareStatement(sqlUpdate);
            pstUpdate.setString(1, idBooking);
            pstUpdate.executeUpdate();

            // 4. Jika kedua proses di atas sukses, simpan permanen
            conn.commit();

        } catch (Exception e) {
            conn.rollback(); // Jika di tengah jalan error, batalkan semuanya
            throw new Exception("Gagal memproses pembayaran: " + e.getMessage());
        } finally {
            conn.setAutoCommit(true);
        }
    }
}
