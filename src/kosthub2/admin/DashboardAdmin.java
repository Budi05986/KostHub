/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package kosthub2.admin;

import kosthub2.auth.FormLogin;
import kosthub2.classkos.UserSession;

/**
 *
 * @author ASUS
 */
public class DashboardAdmin extends javax.swing.JFrame {

    /**
     * Creates new form DashboardAdmin
     */
    public DashboardAdmin() {

        initComponents();
        jtbDashboardAdmin.getTableHeader().setReorderingAllowed(false);
        this.setExtendedState(javax.swing.JFrame.MAXIMIZED_BOTH);
        String namaUser = UserSession.getNamaPengguna();
        lblHalo.setText("Halo, " + namaUser + "!");
        lblSesion.setText( namaUser);
        loadDataDashboard("");
        loadStatistik();
        this.setExtendedState(javax.swing.JFrame.MAXIMIZED_BOTH);
        

        // 1. Ambil header tabelnya (Sesuaikan jTable1 jika beda)
        javax.swing.table.JTableHeader headerTabel = jtbDashboardAdmin.getTableHeader();
        headerTabel.setPreferredSize(new java.awt.Dimension(headerTabel.getWidth(), 35));
        jtbDashboardAdmin.setShowHorizontalLines(true);
        jtbDashboardAdmin.setShowVerticalLines(true);
        jtbDashboardAdmin.setGridColor(new java.awt.Color(230, 230, 230));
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
        for (int i = 0; i < jtbDashboardAdmin.getModel().getColumnCount(); i++) {
            jtbDashboardAdmin.getColumnModel().getColumn(i).setHeaderRenderer(warnaHeader);
        }

    }
    private void loadDataDashboard(String keyword) { // <--- TAMBAH parameter di sini
        javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) jtbDashboardAdmin.getModel();
        model.setRowCount(0);

        try {
            java.sql.Connection conn = kosthub2.classkos.KoneksiDB.getConnection();

            // --- BAGIAN SQL YANG DIUBAH ---
            String sql = "SELECT b.created_at, p.nama_pengguna, k.nomor_kamar, b.status "
                    + "FROM bookings b "
                    + "JOIN pengguna p ON b.user_id = p.id_pengguna "
                    + "JOIN booking_rooms br ON b.Bookings_id = br.booking_id "
                    + "JOIN kamar k ON br.room_id = k.id_kamar "
                    + "WHERE b.status = 'confirmed'"; // Pastikan selalu memfilter yang confirmed

            // Tambahkan pencarian Nama atau Nomor Kamar jika kotak pencarian diisi
            if (keyword != null && !keyword.trim().isEmpty()) {
                sql += " AND (p.nama_pengguna LIKE '%" + keyword + "%' OR k.nomor_kamar LIKE '%" + keyword + "%')";
            }

            sql += " ORDER BY b.created_at DESC";
            // ------------------------------

            java.sql.PreparedStatement pst = conn.prepareStatement(sql);
            java.sql.ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("created_at"), // Kolom Tanggal
                    rs.getString("nama_pengguna"), // Kolom Nama Pengguna
                    rs.getString("nomor_kamar"), // Kolom Tipe Booking (diisi No Kamar)
                    rs.getString("status") // Kolom Status
                });
            }
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Gagal memuat dashboard: " + e.getMessage());
        }
    }
    
    private void loadStatistik() {
        // Siapkan format uang untuk kartu Pendapatan
        java.text.DecimalFormat formatter = new java.text.DecimalFormat("#,###");
        java.text.DecimalFormatSymbols simbol = new java.text.DecimalFormatSymbols();
        simbol.setGroupingSeparator('.');
        formatter.setDecimalFormatSymbols(simbol);

        try {
            java.sql.Connection conn = kosthub2.classkos.KoneksiDB.getConnection();
            
            // --- KARTU 1: TOTAL KAMAR ---
            String sqlKamar = "SELECT COUNT(*) AS total FROM kamar";
            java.sql.ResultSet rsKamar = conn.prepareStatement(sqlKamar).executeQuery();
            if (rsKamar.next()) {
                lblTotalKamar.setText(rsKamar.getString("total") + " Kamar");
            }
            
            // Keterangan kamar tersedia
            String sqlTersedia = "SELECT COUNT(*) AS tersedia FROM kamar WHERE status = 'tersedia'";
            java.sql.ResultSet rsTersedia = conn.prepareStatement(sqlTersedia).executeQuery();
            if (rsTersedia.next()) {
                lblKamarTersedia.setText(rsTersedia.getString("tersedia") + " kamar masih kosong");
            }

            // --- KARTU 2: TOTAL PENGGUNA (PELANGGAN) ---
            // Kita hitung yang role-nya 'pelanggan' saja agar admin tidak ikut kehitung
            String sqlPengguna = "SELECT COUNT(*) AS total_pelanggan FROM pengguna WHERE role = 'pelanggan'";
            java.sql.ResultSet rsPengguna = conn.prepareStatement(sqlPengguna).executeQuery();
            if (rsPengguna.next()) {
                lblTotalPengguna.setText(rsPengguna.getString("total_pelanggan") + " pengguna");
                lblKetPengguna.setText("Akun pelanggan terdaftar"); 
            }

            // --- KARTU 3: TOTAL PENDAPATAN ---
            // Menjumlahkan harga kamar khusus dari pesanan yang sudah lunas (confirmed)
            String sqlPemasukan = "SELECT SUM(k.harga) AS total_pendapatan "
                                + "FROM bookings b "
                                + "JOIN booking_rooms br ON b.Bookings_id = br.booking_id "
                                + "JOIN kamar k ON br.room_id = k.id_kamar "
                                + "WHERE b.status = 'confirmed'";
            
            java.sql.ResultSet rsPemasukan = conn.prepareStatement(sqlPemasukan).executeQuery();
            if (rsPemasukan.next()) {
                long totalUang = rsPemasukan.getLong("total_pendapatan");
                lblTotalPendapatan.setText("Rp " + formatter.format(totalUang));
                lblKetPendapatan.setText("Dari pesanan yang selesai");
            }

        } catch (java.sql.SQLException e) {
            System.out.println("Gagal memuat statistik: " + e.getMessage());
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
        jPanel3 = new javax.swing.JPanel();
        jPanel7 = new javax.swing.JPanel() {
            @Override
            protected void paintComponent(java.awt.Graphics g) {
                super.paintComponent(g);
                java.awt.Graphics2D g2 = (java.awt.Graphics2D) g.create();

                // Fitur anti-pixelate agar lengkungannya halus, tidak bergerigi
                g2.setRenderingHint(java.awt.RenderingHints.KEY_ANTIALIASING, java.awt.RenderingHints.VALUE_ANTIALIAS_ON);

                // Mengambil warna background dari settingan Properties Anda
                g2.setColor(getBackground());

                // Menggambar lengkungan (Angka 30 adalah tingkat kelengkungannya)
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);

                g2.dispose();
            }
        };
        jLabel8 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        btnKamar2 = new javax.swing.JButton();
        lblTotalKamar = new javax.swing.JLabel();
        lblKamarTersedia = new javax.swing.JLabel();
        jPanel8 = new javax.swing.JPanel() {
            @Override
            protected void paintComponent(java.awt.Graphics g) {
                super.paintComponent(g);
                java.awt.Graphics2D g2 = (java.awt.Graphics2D) g.create();

                // Fitur anti-pixelate agar lengkungannya halus, tidak bergerigi
                g2.setRenderingHint(java.awt.RenderingHints.KEY_ANTIALIASING, java.awt.RenderingHints.VALUE_ANTIALIAS_ON);

                // Mengambil warna background dari settingan Properties Anda
                g2.setColor(getBackground());

                // Menggambar lengkungan (Angka 30 adalah tingkat kelengkungannya)
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);

                g2.dispose();
            }
        };
        jLabel14 = new javax.swing.JLabel();
        btnPengguna2 = new javax.swing.JButton();
        lblTotalPengguna = new javax.swing.JLabel();
        lblKetPengguna = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        jPanel9 = new javax.swing.JPanel();
        jLabel19 = new javax.swing.JLabel();
        btnLaporanPemesanan = new javax.swing.JButton();
        lblTotalPendapatan = new javax.swing.JLabel();
        lblKetPendapatan = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jtbDashboardAdmin = new javax.swing.JTable();
        btnDashboard2 = new javax.swing.JButton();
        jLabel15 = new javax.swing.JLabel();
        btnDashboard3 = new javax.swing.JButton();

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

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));

        jPanel1.setBackground(new java.awt.Color(7, 46, 51));

        jLabel3.setFont(new java.awt.Font("Times New Roman", 1, 12)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("HOME");

        btnDashboard.setBackground(new java.awt.Color(5, 22, 26));
        btnDashboard.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btnDashboard.setForeground(new java.awt.Color(255, 255, 255));
        btnDashboard.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Logo/home.png"))); // NOI18N
        btnDashboard.setText("DASHBOARD");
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
        btnPemesanan.setContentAreaFilled(false);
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
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 289, Short.MAX_VALUE)
                .addComponent(btnKeluar, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        jLabel3.getAccessibleContext().setAccessibleName("PENGGUNA:");

        jLabel10.setFont(new java.awt.Font("Stencil", 1, 24)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(5, 22, 26));
        jLabel10.setText("DASHBOARD");

        lblHalo.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        lblHalo.setForeground(new java.awt.Color(7, 46, 51));
        lblHalo.setText("null");

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));

        jPanel7.setBackground(new java.awt.Color(12, 112, 117));

        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Logo/king_bed.png"))); // NOI18N
        jLabel8.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        jLabel11.setFont(new java.awt.Font("Times New Roman", 1, 12)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(255, 255, 255));
        jLabel11.setText("TOTAL KAMAR");

        btnKamar2.setFont(new java.awt.Font("STFangsong", 1, 18)); // NOI18N
        btnKamar2.setForeground(new java.awt.Color(255, 255, 255));
        btnKamar2.setText(">");
        btnKamar2.setBorder(null);
        btnKamar2.setContentAreaFilled(false);
        btnKamar2.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        btnKamar2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKamar2ActionPerformed(evt);
            }
        });

        lblTotalKamar.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        lblTotalKamar.setForeground(new java.awt.Color(255, 255, 255));
        lblTotalKamar.setText("jLabel12");

        lblKamarTersedia.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        lblKamarTersedia.setForeground(new java.awt.Color(255, 255, 255));
        lblKamarTersedia.setText("jLabel13");

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel8)
                .addGap(18, 18, 18)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTotalKamar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel7Layout.createSequentialGroup()
                                .addComponent(jLabel11)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnKamar2, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(lblKamarTersedia))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel11)
                            .addComponent(btnKamar2))
                        .addGap(18, 18, 18)
                        .addComponent(lblTotalKamar)
                        .addGap(18, 18, 18)
                        .addComponent(lblKamarTersedia)
                        .addGap(0, 21, Short.MAX_VALUE)))
                .addContainerGap())
        );

        jPanel8.setBackground(new java.awt.Color(12, 112, 117));

        jLabel14.setFont(new java.awt.Font("Times New Roman", 1, 12)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(255, 255, 255));
        jLabel14.setText("TOTAL PENGGUNA");

        btnPengguna2.setFont(new java.awt.Font("STFangsong", 1, 18)); // NOI18N
        btnPengguna2.setForeground(new java.awt.Color(255, 255, 255));
        btnPengguna2.setText(">");
        btnPengguna2.setBorder(null);
        btnPengguna2.setContentAreaFilled(false);
        btnPengguna2.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        btnPengguna2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPengguna2ActionPerformed(evt);
            }
        });

        lblTotalPengguna.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        lblTotalPengguna.setForeground(new java.awt.Color(255, 255, 255));
        lblTotalPengguna.setText("jLabel12");

        lblKetPengguna.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        lblKetPengguna.setForeground(new java.awt.Color(255, 255, 255));
        lblKetPengguna.setText("jLabel13");

        jLabel22.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Logo/person2.png"))); // NOI18N
        jLabel22.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel8Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel22)
                .addGap(18, 18, 18)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTotalPengguna, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel8Layout.createSequentialGroup()
                        .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel8Layout.createSequentialGroup()
                                .addComponent(jLabel14)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnPengguna2, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(lblKetPengguna))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel14)
                    .addComponent(btnPengguna2))
                .addGap(18, 18, 18)
                .addComponent(lblTotalPengguna)
                .addGap(18, 18, 18)
                .addComponent(lblKetPengguna)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel22, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanel9.setBackground(new java.awt.Color(12, 112, 117));

        jLabel19.setFont(new java.awt.Font("Times New Roman", 1, 12)); // NOI18N
        jLabel19.setForeground(new java.awt.Color(255, 255, 255));
        jLabel19.setText("TOTAL PENDAPATAN");

        btnLaporanPemesanan.setFont(new java.awt.Font("STFangsong", 1, 18)); // NOI18N
        btnLaporanPemesanan.setForeground(new java.awt.Color(255, 255, 255));
        btnLaporanPemesanan.setText(">");
        btnLaporanPemesanan.setBorder(null);
        btnLaporanPemesanan.setContentAreaFilled(false);
        btnLaporanPemesanan.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        btnLaporanPemesanan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLaporanPemesananActionPerformed(evt);
            }
        });

        lblTotalPendapatan.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        lblTotalPendapatan.setForeground(new java.awt.Color(255, 255, 255));
        lblTotalPendapatan.setText("jLabel12");

        lblKetPendapatan.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        lblKetPendapatan.setForeground(new java.awt.Color(255, 255, 255));
        lblKetPendapatan.setText("jLabel13");

        jLabel23.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Logo/money.png"))); // NOI18N
        jLabel23.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel23)
                .addGap(18, 18, 18)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTotalPendapatan)
                    .addGroup(jPanel9Layout.createSequentialGroup()
                        .addComponent(jLabel19)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnLaporanPemesanan, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(lblKetPendapatan))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel19)
                    .addComponent(btnLaporanPemesanan))
                .addGap(18, 18, 18)
                .addComponent(lblTotalPendapatan)
                .addGap(18, 18, 18)
                .addComponent(lblKetPendapatan)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel23, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jPanel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(56, 56, 56))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jtbDashboardAdmin.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jtbDashboardAdmin.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Tanggal", "Nama Pengguna", "Nomor Kamar", "Status"
            }
        ));
        jtbDashboardAdmin.setRowHeight(30);
        jtbDashboardAdmin.setSelectionBackground(new java.awt.Color(12, 112, 117));
        jtbDashboardAdmin.setShowHorizontalLines(true);
        jtbDashboardAdmin.setShowVerticalLines(true);
        jScrollPane1.setViewportView(jtbDashboardAdmin);

        btnDashboard2.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        btnDashboard2.setForeground(new java.awt.Color(12, 112, 117));
        btnDashboard2.setText("Dashboard");
        btnDashboard2.setContentAreaFilled(false);
        btnDashboard2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDashboard2ActionPerformed(evt);
            }
        });

        jLabel15.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel15.setText(">");

        btnDashboard3.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N
        btnDashboard3.setForeground(new java.awt.Color(5, 22, 26));
        btnDashboard3.setText("Dashboard");
        btnDashboard3.setContentAreaFilled(false);
        btnDashboard3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDashboard3ActionPerformed(evt);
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
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 258, Short.MAX_VALUE))
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1)
                            .addGroup(jPanel6Layout.createSequentialGroup()
                                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel10)
                                    .addComponent(lblHalo, javax.swing.GroupLayout.PREFERRED_SIZE, 148, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(jPanel6Layout.createSequentialGroup()
                                        .addComponent(btnDashboard2)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jLabel15)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(btnDashboard3)))
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addContainerGap())))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnDashboard2)
                    .addComponent(jLabel15)
                    .addComponent(btnDashboard3))
                .addGap(18, 18, 18)
                .addComponent(jLabel10)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblHalo)
                .addGap(18, 18, 18)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1)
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

    private void btnKamar2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKamar2ActionPerformed
        // TODO add your handling code here:
        MenuKamar reg = new MenuKamar();
        reg.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnKamar2ActionPerformed

    private void btnPengguna2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPengguna2ActionPerformed
        // TODO add your handling code here:
        MenuPelanggan reg = new MenuPelanggan();
        reg.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnPengguna2ActionPerformed

    private void btnLaporanPemesananActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLaporanPemesananActionPerformed
        // TODO add your handling code here:
        MenuLaporanPemesanan reg = new MenuLaporanPemesanan();
        reg.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnLaporanPemesananActionPerformed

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

    private void btnDashboard2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDashboard2ActionPerformed
        // TODO add your handling code here:
        DashboardAdmin reg = new DashboardAdmin();
        reg.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnDashboard2ActionPerformed

    private void btnDashboard3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDashboard3ActionPerformed
        // TODO add your handling code here:
        DashboardAdmin reg = new DashboardAdmin();
        reg.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnDashboard3ActionPerformed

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
            java.util.logging.Logger.getLogger(DashboardAdmin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(DashboardAdmin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(DashboardAdmin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(DashboardAdmin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new DashboardAdmin().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdmin;
    private javax.swing.JButton btnCari;
    private javax.swing.JButton btnDashboard;
    private javax.swing.JButton btnDashboard2;
    private javax.swing.JButton btnDashboard3;
    private javax.swing.JButton btnKamar;
    private javax.swing.JButton btnKamar2;
    private javax.swing.JButton btnKeluar;
    private javax.swing.JButton btnLaporan;
    private javax.swing.JButton btnLaporanPemesanan;
    private javax.swing.JButton btnPemesanan;
    private javax.swing.JButton btnPengaturan;
    private javax.swing.JButton btnPengguna;
    private javax.swing.JButton btnPengguna2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jtbDashboardAdmin;
    private javax.swing.JTextField jtfCari;
    private javax.swing.JLabel lblHalo;
    private javax.swing.JLabel lblKamarTersedia;
    private javax.swing.JLabel lblKetPendapatan;
    private javax.swing.JLabel lblKetPengguna;
    private javax.swing.JLabel lblSesion;
    private javax.swing.JLabel lblTotalKamar;
    private javax.swing.JLabel lblTotalPendapatan;
    private javax.swing.JLabel lblTotalPengguna;
    // End of variables declaration//GEN-END:variables
}
