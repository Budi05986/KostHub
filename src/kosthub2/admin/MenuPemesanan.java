/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package kosthub2.admin;

import kosthub2.MenuDetailPesanan;
import kosthub2.auth.FormLogin;
import kosthub2.classkos.UserSession;

/**
 *
 * @author ASUS
 */
public class MenuPemesanan extends javax.swing.JFrame {

    /**
     * Creates new form MenuPemesanan
     */
    public MenuPemesanan() {

        initComponents();
        jtbPemesanan.getTableHeader().setReorderingAllowed(false);
        loadDataPemesanan("");
        this.setExtendedState(javax.swing.JFrame.MAXIMIZED_BOTH);
        String namaUser = UserSession.getNamaPengguna();
        lblHalo.setText("Halo, " + namaUser + "!");
        lblSesion.setText( namaUser);
        // 1. Ambil header tabelnya (Sesuaikan jTable1 jika beda)
        javax.swing.table.JTableHeader headerTabel = jtbPemesanan.getTableHeader();
        headerTabel.setPreferredSize(new java.awt.Dimension(headerTabel.getWidth(), 35));
        jtbPemesanan.setShowHorizontalLines(true);
        jtbPemesanan.setShowVerticalLines(true);
        jtbPemesanan.setGridColor(new java.awt.Color(230, 230, 230));
        headerTabel.setPreferredSize(new java.awt.Dimension(headerTabel.getWidth(), 35));
        javax.swing.table.DefaultTableCellRenderer warnaHeader = new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            public java.awt.Component getTableCellRendererComponent(javax.swing.JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {

                java.awt.Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                c.setBackground(new java.awt.Color(7, 46, 51));
                c.setForeground(java.awt.Color.WHITE);
                c.setFont(new java.awt.Font("Times New Roman", java.awt.Font.BOLD, 18));
                ((javax.swing.JComponent) c).setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 1, java.awt.Color.WHITE));

                return c;
            }
        };

        warnaHeader.setHorizontalAlignment(javax.swing.JLabel.CENTER);
        for (int i = 0; i < jtbPemesanan.getModel().getColumnCount(); i++) {
            jtbPemesanan.getColumnModel().getColumn(i).setHeaderRenderer(warnaHeader);
        }
    }

    private void loadDataPemesanan(String keyword) { // <--- TAMBAH Parameter di sini
        javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) jtbPemesanan.getModel();
        model.setRowCount(0);

        // Tambahkan formatter agar harga tampil rapi dengan titik ribuan
        java.text.DecimalFormat formatter = new java.text.DecimalFormat("#,###");
        java.text.DecimalFormatSymbols simbol = new java.text.DecimalFormatSymbols();
        simbol.setGroupingSeparator('.');
        formatter.setDecimalFormatSymbols(simbol);

        try {
            java.sql.Connection conn = kosthub2.classkos.KoneksiDB.getConnection();

            // --- BAGIAN SQL YANG DIUBAH ---
            String sql = "SELECT b.Bookings_id, p.nama_pengguna, k.nomor_kamar, "
                    + "b.check_in_date, b.check_out_date, k.harga, b.status "
                    + "FROM bookings b "
                    + "JOIN pengguna p ON b.user_id = p.id_pengguna "
                    + "JOIN booking_rooms br ON b.Bookings_id = br.booking_id "
                    + "JOIN kamar k ON br.room_id = k.id_kamar ";

            // Tambahkan filter pencarian (Nama, Nomor Kamar, atau ID Pesanan)
            if (keyword != null && !keyword.trim().isEmpty()) {
                sql += " WHERE p.nama_pengguna LIKE '%" + keyword + "%' "
                        + "OR k.nomor_kamar LIKE '%" + keyword + "%' "
                        + "OR b.Bookings_id LIKE '%" + keyword + "%' ";
            }

            sql += " ORDER BY b.Bookings_id DESC";
            // ------------------------------

            java.sql.PreparedStatement pst = conn.prepareStatement(sql);
            java.sql.ResultSet rs = pst.executeQuery();

            int no = 1;
            while (rs.next()) {
                long hargaKamarAngka = rs.getLong("harga"); // Ambil harga sebagai angka

                model.addRow(new Object[]{
                    no++,
                    rs.getString("Bookings_id"), // Kolom 1
                    rs.getString("nama_pengguna"), // Kolom 2
                    rs.getString("nomor_kamar"), // Kolom 3
                    rs.getString("check_in_date"), // Kolom 4
                    rs.getString("check_out_date"), // Kolom 5
                    "Rp " + formatter.format(hargaKamarAngka), // Kolom 6 (Dengan format titik)
                    rs.getString("status") // Kolom 7
                });
            }
        } catch (java.sql.SQLException e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Gagal memuat data pemesanan: " + e.getMessage());
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        jPanel4 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        lblSesion = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jtfCari = new javax.swing.JTextField();
        btnCari = new javax.swing.JButton();
        jPanel6 = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        btnDashboard = new javax.swing.JButton();
        btnAdmin = new javax.swing.JButton();
        btnPengguna = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        btnKamar = new javax.swing.JButton();
        btnPengaturan = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        btnPemesanan = new javax.swing.JButton();
        btnLaporan = new javax.swing.JButton();
        btnKeluar = new javax.swing.JButton();
        jLabel10 = new javax.swing.JLabel();
        lblHalo = new javax.swing.JLabel();
        btnKonfirmasi = new javax.swing.JButton();
        btnTolak = new javax.swing.JButton();
        btnDetail = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jtbPemesanan = new javax.swing.JTable();
        btnDashboard2 = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();
        btnPemesanan2 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel4.setLayout(new java.awt.BorderLayout());

        jPanel5.setBackground(new java.awt.Color(5, 22, 26));

        jLabel1.setFont(new java.awt.Font("Stencil", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("KOST");

        jLabel2.setFont(new java.awt.Font("Stencil", 1, 36)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(54, 173, 163));
        jLabel2.setText("HUB");

        jLabel7.setFont(new java.awt.Font("Stencil", 1, 18)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("ADMIN");
        jLabel7.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);

        lblSesion.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        lblSesion.setForeground(new java.awt.Color(255, 255, 255));
        lblSesion.setText("jLabel8");
        lblSesion.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        jLabel9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Logo/orang.png"))); // NOI18N
        jLabel9.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        jPanel2.setBackground(new java.awt.Color(5, 22, 26));
        jPanel2.setLayout(new java.awt.GridBagLayout());

        jtfCari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jtfCariActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.ipadx = 334;
        gridBagConstraints.ipady = 13;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(29, 118, 26, 0);
        jPanel2.add(jtfCari, gridBagConstraints);

        btnCari.setBackground(new java.awt.Color(7, 46, 51));
        btnCari.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btnCari.setForeground(new java.awt.Color(255, 255, 255));
        btnCari.setText("CARI");
        btnCari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCariActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.ipady = 9;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(29, 6, 26, 146);
        jPanel2.add(btnCari, gridBagConstraints);

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel9)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lblSesion, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, 114, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                        .addComponent(jLabel9)
                        .addGap(10, 10, 10))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblSesion, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );

        jPanel4.add(jPanel5, java.awt.BorderLayout.NORTH);

        jPanel1.setBackground(new java.awt.Color(7, 46, 51));

        jLabel3.setFont(new java.awt.Font("Times New Roman", 1, 12)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("HOME");

        btnDashboard.setBackground(new java.awt.Color(5, 22, 26));
        btnDashboard.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btnDashboard.setForeground(new java.awt.Color(255, 255, 255));
        btnDashboard.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Logo/home.png"))); // NOI18N
        btnDashboard.setText("DASHBOARD");
        btnDashboard.setContentAreaFilled(false);
        btnDashboard.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnDashboard.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDashboardActionPerformed(evt);
            }
        });

        btnAdmin.setBackground(new java.awt.Color(5, 22, 26));
        btnAdmin.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btnAdmin.setForeground(new java.awt.Color(255, 255, 255));
        btnAdmin.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Logo/person.png"))); // NOI18N
        btnAdmin.setText("ADMIN");
        btnAdmin.setContentAreaFilled(false);
        btnAdmin.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnAdmin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAdminActionPerformed(evt);
            }
        });

        btnPengguna.setBackground(new java.awt.Color(5, 22, 26));
        btnPengguna.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btnPengguna.setForeground(new java.awt.Color(255, 255, 255));
        btnPengguna.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Logo/person.png"))); // NOI18N
        btnPengguna.setText("PENGGUNA");
        btnPengguna.setContentAreaFilled(false);
        btnPengguna.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnPengguna.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPenggunaActionPerformed(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Times New Roman", 1, 12)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("PENGGUNA");

        jLabel5.setFont(new java.awt.Font("Times New Roman", 1, 12)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("RUANGAN");

        btnKamar.setBackground(new java.awt.Color(5, 22, 26));
        btnKamar.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btnKamar.setForeground(new java.awt.Color(255, 255, 255));
        btnKamar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Logo/kamar.png"))); // NOI18N
        btnKamar.setText("KAMAR");
        btnKamar.setContentAreaFilled(false);
        btnKamar.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnKamar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKamarActionPerformed(evt);
            }
        });

        btnPengaturan.setBackground(new java.awt.Color(5, 22, 26));
        btnPengaturan.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btnPengaturan.setForeground(new java.awt.Color(255, 255, 255));
        btnPengaturan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Logo/settings.png"))); // NOI18N
        btnPengaturan.setText("PENGATURAN KOST");
        btnPengaturan.setContentAreaFilled(false);
        btnPengaturan.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnPengaturan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPengaturanActionPerformed(evt);
            }
        });

        jLabel6.setFont(new java.awt.Font("Times New Roman", 1, 12)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("TRANSAKSI");

        btnPemesanan.setBackground(new java.awt.Color(5, 22, 26));
        btnPemesanan.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btnPemesanan.setForeground(new java.awt.Color(255, 255, 255));
        btnPemesanan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Logo/book.png"))); // NOI18N
        btnPemesanan.setText("PEMESANAN");
        btnPemesanan.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnPemesanan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPemesananActionPerformed(evt);
            }
        });

        btnLaporan.setBackground(new java.awt.Color(5, 22, 26));
        btnLaporan.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btnLaporan.setForeground(new java.awt.Color(255, 255, 255));
        btnLaporan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Logo/laporan.png"))); // NOI18N
        btnLaporan.setText("LAPORAN PEMESANAN");
        btnLaporan.setContentAreaFilled(false);
        btnLaporan.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnLaporan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLaporanActionPerformed(evt);
            }
        });

        btnKeluar.setBackground(new java.awt.Color(5, 22, 26));
        btnKeluar.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btnKeluar.setForeground(new java.awt.Color(255, 255, 255));
        btnKeluar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Logo/logout.png"))); // NOI18N
        btnKeluar.setText("KELUAR");
        btnKeluar.setContentAreaFilled(false);
        btnKeluar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKeluarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnAdmin, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnDashboard, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnPengguna, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnKamar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnPengaturan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4)
                            .addComponent(jLabel5)
                            .addComponent(jLabel6))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(btnPemesanan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnLaporan, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnKeluar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(45, 45, 45)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnDashboard, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnAdmin, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnPengguna, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnKamar, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnPengaturan, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnPemesanan, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnLaporan, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 150, Short.MAX_VALUE)
                .addComponent(btnKeluar, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        jLabel10.setFont(new java.awt.Font("Stencil", 1, 24)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(5, 22, 26));
        jLabel10.setText("daftar pesanan");

        lblHalo.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        lblHalo.setForeground(new java.awt.Color(7, 46, 51));
        lblHalo.setText("null");

        btnKonfirmasi.setBackground(new java.awt.Color(7, 46, 51));
        btnKonfirmasi.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btnKonfirmasi.setForeground(new java.awt.Color(255, 255, 255));
        btnKonfirmasi.setText("KONFIRMASI PEMBAYARAN");
        btnKonfirmasi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKonfirmasiActionPerformed(evt);
            }
        });

        btnTolak.setBackground(new java.awt.Color(7, 46, 51));
        btnTolak.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btnTolak.setForeground(new java.awt.Color(255, 255, 255));
        btnTolak.setText("TOLAK");
        btnTolak.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTolakActionPerformed(evt);
            }
        });

        btnDetail.setBackground(new java.awt.Color(7, 46, 51));
        btnDetail.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btnDetail.setForeground(new java.awt.Color(255, 255, 255));
        btnDetail.setText("DETAIL PESANAN");
        btnDetail.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDetailActionPerformed(evt);
            }
        });

        jtbPemesanan.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jtbPemesanan.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "No", "ID Pesanan", "Nama Penyewa", "Nomor Kamar", "Check-In", "Check-Out", "Total Kamar", "Status"
            }
        ));
        jtbPemesanan.setRowHeight(30);
        jtbPemesanan.setSelectionBackground(new java.awt.Color(12, 112, 117));
        jtbPemesanan.setShowHorizontalLines(true);
        jtbPemesanan.setShowVerticalLines(true);
        jScrollPane1.setViewportView(jtbPemesanan);

        btnDashboard2.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        btnDashboard2.setForeground(new java.awt.Color(12, 112, 117));
        btnDashboard2.setText("Dashboard");
        btnDashboard2.setContentAreaFilled(false);
        btnDashboard2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDashboard2ActionPerformed(evt);
            }
        });

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel8.setText(">");

        btnPemesanan2.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        btnPemesanan2.setForeground(new java.awt.Color(5, 22, 26));
        btnPemesanan2.setText("Pemesanan");
        btnPemesanan2.setContentAreaFilled(false);
        btnPemesanan2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPemesanan2ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addComponent(lblHalo, javax.swing.GroupLayout.PREFERRED_SIZE, 211, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                                .addGap(0, 493, Short.MAX_VALUE)
                                .addComponent(btnDetail)
                                .addGap(18, 18, 18)
                                .addComponent(btnTolak)
                                .addGap(18, 18, 18)
                                .addComponent(btnKonfirmasi))
                            .addGroup(jPanel6Layout.createSequentialGroup()
                                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel10)
                                    .addGroup(jPanel6Layout.createSequentialGroup()
                                        .addComponent(btnDashboard2)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jLabel8)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(btnPemesanan2)))
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addComponent(jScrollPane1))
                        .addContainerGap())))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnDashboard2)
                    .addComponent(jLabel8)
                    .addComponent(btnPemesanan2))
                .addGap(18, 18, 18)
                .addComponent(jLabel10)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblHalo)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1)
                .addGap(18, 18, 18)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnKonfirmasi, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnTolak, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnDetail, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        jPanel4.add(jPanel6, java.awt.BorderLayout.CENTER);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jtfCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jtfCariActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jtfCariActionPerformed

    private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariActionPerformed
        // TODO add your handling code here:
        String keyword = jtfCari.getText();

        // Panggil method loadDataPemesanan dengan kata kunci tersebut
        loadDataPemesanan(keyword);
    }//GEN-LAST:event_btnCariActionPerformed

    private void btnKonfirmasiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKonfirmasiActionPerformed
        // TODO add your handling code here:
        int baris = jtbPemesanan.getSelectedRow();
        if (baris == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "Pilih pesanan yang ingin dikonfirmasi!");
            return;
        }

        // Ambil ID Pesanan (berada di kolom ke-2 / indeks 1)
        String idPesanan = jtbPemesanan.getValueAt(baris, 1).toString();
        String statusSaatIni = jtbPemesanan.getValueAt(baris, 7).toString();

        if (statusSaatIni.equalsIgnoreCase("confirmed")) {
            javax.swing.JOptionPane.showMessageDialog(this, "Pesanan ini sudah dikonfirmasi sebelumnya!");
            return;
        }

        int yakin = javax.swing.JOptionPane.showConfirmDialog(this,
                "Apakah Anda yakin ingin mengkonfirmasi pembayaran untuk ID Pesanan: " + idPesanan + "?",
                "Konfirmasi",
                javax.swing.JOptionPane.YES_NO_OPTION);

        if (yakin == javax.swing.JOptionPane.YES_OPTION) {
            try {
                java.sql.Connection conn = kosthub2.classkos.KoneksiDB.getConnection();

                // Perhatikan WHERE-nya memakai Bookings_id sesuai database kamu
                String sqlBooking = "UPDATE bookings SET status = 'confirmed' WHERE Bookings_id = ?";
                java.sql.PreparedStatement pstBooking = conn.prepareStatement(sqlBooking);
                pstBooking.setString(1, idPesanan);
                pstBooking.executeUpdate();

                javax.swing.JOptionPane.showMessageDialog(this, "Pembayaran berhasil dikonfirmasi!");

                // Refresh tabel
                loadDataPemesanan("");

            } catch (java.sql.SQLException e) {
                javax.swing.JOptionPane.showMessageDialog(this, "Gagal mengkonfirmasi: " + e.getMessage());
            }
        }

    }//GEN-LAST:event_btnKonfirmasiActionPerformed

    private void btnDetailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDetailActionPerformed
        // TODO add your handling code here:
        int baris = jtbPemesanan.getSelectedRow();
        if (baris == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "Silakan pilih pesanan di tabel terlebih dahulu!");
            return;
        }

        // Mengambil Bookings_id dari kolom ke-2 (index 1)
        String idBooking = jtbPemesanan.getValueAt(baris, 1).toString();

        // Membuka JDialog DetailPesanan dan mengirimkan ID-nya
        MenuDetailPesanan detail = new MenuDetailPesanan(this, true, idBooking);
        detail.setVisible(true);
    }//GEN-LAST:event_btnDetailActionPerformed

    private void btnTolakActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTolakActionPerformed
        // TODO add your handling code here:
        int baris = jtbPemesanan.getSelectedRow();
        if (baris == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "Pilih pesanan yang ingin ditolak!");
            return;
        }

        String idPesanan = jtbPemesanan.getValueAt(baris, 1).toString();
        String statusSaatIni = jtbPemesanan.getValueAt(baris, 7).toString();

        if (statusSaatIni.equalsIgnoreCase("cancelled") || statusSaatIni.equalsIgnoreCase("confirmed")) {
            javax.swing.JOptionPane.showMessageDialog(this, "Pesanan ini sudah diproses sebelumnya!");
            return;
        }

        int yakin = javax.swing.JOptionPane.showConfirmDialog(this,
                "Apakah Anda yakin ingin MENOLAK pesanan: " + idPesanan + "?",
                "Konfirmasi Penolakan",
                javax.swing.JOptionPane.YES_NO_OPTION);

        if (yakin == javax.swing.JOptionPane.YES_OPTION) {
            try {
                java.sql.Connection conn = kosthub2.classkos.KoneksiDB.getConnection();
                String sqlBooking = "UPDATE bookings SET status = 'cancelled' WHERE Bookings_id = ?";
                java.sql.PreparedStatement pstBooking = conn.prepareStatement(sqlBooking);
                pstBooking.setString(1, idPesanan);
                pstBooking.executeUpdate();

                javax.swing.JOptionPane.showMessageDialog(this, "Pesanan berhasil ditolak!");
                loadDataPemesanan("");

            } catch (java.sql.SQLException e) {
                javax.swing.JOptionPane.showMessageDialog(this, "Gagal menolak pesanan: " + e.getMessage());
            }
        }
    }//GEN-LAST:event_btnTolakActionPerformed

    private void btnDashboardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDashboardActionPerformed
        // TODO add your handling code here:
        DashboardAdmin reg = new DashboardAdmin();
        reg.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnDashboardActionPerformed

    private void btnAdminActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAdminActionPerformed
        // TODO add your handling code here:
        MenuAdmin reg = new MenuAdmin();
        reg.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnAdminActionPerformed

    private void btnPenggunaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPenggunaActionPerformed
        // TODO add your handling code here:
        MenuPelanggan reg = new MenuPelanggan();
        reg.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnPenggunaActionPerformed

    private void btnKamarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKamarActionPerformed
        // TODO add your handling code here:
        MenuKamar reg = new MenuKamar();
        reg.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnKamarActionPerformed

    private void btnPengaturanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPengaturanActionPerformed
        // TODO add your handling code here:
        MenuPengaturanKost reg = new MenuPengaturanKost();
        reg.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnPengaturanActionPerformed

    private void btnPemesananActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPemesananActionPerformed
        // TODO add your handling code here:
        MenuPemesanan reg = new MenuPemesanan();
        reg.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnPemesananActionPerformed

    private void btnLaporanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLaporanActionPerformed
        // TODO add your handling code here:
        MenuLaporanPemesanan reg = new MenuLaporanPemesanan();
        reg.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnLaporanActionPerformed

    private void btnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKeluarActionPerformed
        // TODO add your handling code here:
        int konfirmasi = javax.swing.JOptionPane.showConfirmDialog(this,
                "Apakah Anda yakin ingin keluar dari akun ini?",
                "Konfirmasi Log Out",
                javax.swing.JOptionPane.YES_NO_OPTION,
                javax.swing.JOptionPane.QUESTION_MESSAGE);

        // 2. Cek pilihan pengguna
        if (konfirmasi == javax.swing.JOptionPane.YES_OPTION) {
            FormLogin login = new FormLogin();
            login.setVisible(true);
            this.dispose(); 
        }
    }//GEN-LAST:event_btnKeluarActionPerformed

    private void btnDashboard2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDashboard2ActionPerformed
        // TODO add your handling code here:
        DashboardAdmin reg = new DashboardAdmin();
        reg.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnDashboard2ActionPerformed

    private void btnPemesanan2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPemesanan2ActionPerformed
        // TODO add your handling code here:
        MenuPemesanan reg = new MenuPemesanan();
        reg.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnPemesanan2ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(MenuPemesanan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(MenuPemesanan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(MenuPemesanan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(MenuPemesanan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new MenuPemesanan().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdmin;
    private javax.swing.JButton btnCari;
    private javax.swing.JButton btnDashboard;
    private javax.swing.JButton btnDashboard2;
    private javax.swing.JButton btnDetail;
    private javax.swing.JButton btnKamar;
    private javax.swing.JButton btnKeluar;
    private javax.swing.JButton btnKonfirmasi;
    private javax.swing.JButton btnLaporan;
    private javax.swing.JButton btnPemesanan;
    private javax.swing.JButton btnPemesanan2;
    private javax.swing.JButton btnPengaturan;
    private javax.swing.JButton btnPengguna;
    private javax.swing.JButton btnTolak;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jtbPemesanan;
    private javax.swing.JTextField jtfCari;
    private javax.swing.JLabel lblHalo;
    private javax.swing.JLabel lblSesion;
    // End of variables declaration//GEN-END:variables
}
