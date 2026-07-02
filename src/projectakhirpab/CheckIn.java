/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package projectakhirpab;

/**
 *
 * @author user
 */


// --- BAGIAN IMPORT LIBRARY ---


// --- BAGIAN IMPORT LIBRARY ---
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;

/**
 * Halaman Manajemen Check-In Hotel Isekai
 * @author HafizChrisna
 */


// --- BAGIAN IMPORT LIBRARY ---
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 * Halaman Manajemen Check-In Hotel Isekai
 * @author HafizChrisna
 */
public class CheckIn extends javax.swing.JFrame {
    
    private void tampilkanDenahKamar() {
    // Bersihkan panel terlebih dahulu agar tidak double saat di-refresh
    jPanel7.removeAll();
    jPanel8.removeAll();

    try {
        Connection conn = Koneksi.configDB();
        // Mengambil semua data kamar diurutkan berdasarkan nomor kamar
        String sql = "SELECT * FROM tb_kamar ORDER BY nomor_kamar ASC";
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            String noKamar = rs.getString("nomor_kamar");
            String tipeKamar = rs.getString("tipe_kamar");
            String statusKamar = rs.getString("status"); // Asumsi kolom status berisi 'Kosong' atau 'Terisi'

            // 1. Membuat objek tombol baru secara dinamis
            javax.swing.JButton btnKamar = new javax.swing.JButton(noKamar);
            btnKamar.setFont(new java.awt.Font("Segoe UI", 1, 12));

            // 4. Perbedaan warna antara nomor kamar kosong maupun terisi
            if (statusKamar.equalsIgnoreCase("Kosong")) {
                btnKamar.setBackground(new java.awt.Color(153,255,255)); // Hijau [204,255,204]
                btnKamar.setEnabled(true); // Bisa diklik untuk check-in
            } else {
                btnKamar.setBackground(new java.awt.Color(255, 102, 102)); // Merah [255,102,102]
                btnKamar.setEnabled(false); // Terkunci karena sudah ada orangnya
            }

            // 2 & 3. Logika Aksi ketika tombol kamar ditekan
            btnKamar.addActionListener(new java.awt.event.ActionListener() {
                public void actionPerformed(java.awt.event.ActionEvent evt) {
                    // Otomatis set teks nomor kamar sesuai nama tombol
                    txtNomorKamar.setText(noKamar);

                    // Logika penentuan deposit berdasarkan tipe kamar
                    if (tipeKamar.equalsIgnoreCase("Standard")) {
                        txtDeposit.setText("100000");
                    } else if (tipeKamar.equalsIgnoreCase("Deluxe")) {
                        txtDeposit.setText("200000");
                    }
                }
            });

            // Kelompokkan tombol ke dalam panel yang sesuai berdasarkan tipe di database
            if (tipeKamar.equalsIgnoreCase("Standard")) {
                jPanel7.add(btnKamar);
            } else if (tipeKamar.equalsIgnoreCase("Deluxe")) {
                jPanel8.add(btnKamar);
            }
        }

        // Segarkan ulang tampilan panel di layar
        jPanel7.revalidate();
        jPanel7.repaint();
        jPanel8.revalidate();
        jPanel8.repaint();

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Gagal memuat denah kamar: " + e.getMessage());
    }
}
    private void loadDataBooking() {
    // Membuat model tabel khusus yang mengunci semua kolom agar tidak bisa diketik/diedit
    DefaultTableModel model = new DefaultTableModel(
        new Object[][]{}, 
        new String[]{"ID Book", "Nama Tamu", "Tipe Kamar", "Aksi"}
    ) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false; // SEMUA KOLOM (termasuk aksi) TIDAK BISA DIKETIK / DIEDIT
        }
    };
    
    tblBooking.setModel(model);

    try {
        Connection conn = Koneksi.configDB();
        // Mengambil semua data untuk tes awal
        String sql = "SELECT id_book, nama_tamu, tipe_kamar FROM tb_booking WHERE status_booking = 'Pending'";
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getString("id_book"),
                rs.getString("nama_tamu"),
                rs.getString("tipe_kamar"),
                "<html><font color='blue'><u>Tampilkan</u></font></html>" // Teks biru bergaris bawah agar seperti tombol link
            });
        }
        
        tblBooking.revalidate();
        tblBooking.repaint();

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Gagal memuat data booking: " + e.getMessage());
    }
}
    
    private void cariDataBooking(String keyword) {
    DefaultTableModel model = new DefaultTableModel(
        new Object[][]{}, 
        new String[]{"ID Book", "Nama Tamu", "Tipe Kamar", "Aksi"}
    ) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false; // Tetap kunci agar tidak bisa diketik
        }
    };
    
    tblBooking.setModel(model);

    try {
        Connection conn = Koneksi.configDB();
        // Menggunakan LIKE agar pencarian lebih fleksibel (misal ketik "B" saja, semua ID berawalan B muncul)
        String sql = "SELECT id_book, nama_tamu, tipe_kamar FROM tb_booking WHERE id_book LIKE ? AND status_booking = 'Pending'";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, "%" + keyword + "%");
        ResultSet rs = ps.executeQuery();

        int counter = 0;
        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getString("id_book"),
                rs.getString("nama_tamu"),
                rs.getString("tipe_kamar"),
                "<html><font color='blue'><u>Tampilkan</u></font></html>"
            });
            counter++;
        }

        if (counter == 0) {
            JOptionPane.showMessageDialog(this, "Data reservasi dengan ID: " + keyword + " tidak ditemukan.");
            // Jika tidak ketemu, tampilkan kembali semua data secara utuh
            loadDataBooking(); 
        }

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Gagal mencari data: " + e.getMessage());
    }
}

    // --- BAGIAN CONSTRUCTOR (Sudah dibersihkan dan dijamin tidak merah lagi) ---
    public CheckIn() {
        initComponents();
        tampilkanDenahKamar();
        loadDataBooking();
        // Cukup biarkan initComponents() saja di sini. 
        // Logika pengisian teks nomor kamar sudah aman di tombol masing-masing.
    }

    // --- FUNGSI KUSTOM (Bisa dihapus jika Anda langsung mengetik di dalam button) ---
    // Tapi jika masih ingin digunakan, fungsi ini bisa tetap diletakkan di sini.
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTextField7 = new javax.swing.JTextField();
        jButton16 = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        txtKonfirmasiIDBook = new javax.swing.JTextField();
        txtNamaTamu = new javax.swing.JTextField();
        txtNIK = new javax.swing.JTextField();
        txtNoHP = new javax.swing.JTextField();
        txtTipeKamar = new javax.swing.JTextField();
        txtTglCheckIn = new javax.swing.JTextField();
        txtTglCheckOut = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        txtNomorKamar = new javax.swing.JTextField();
        jLabel13 = new javax.swing.JLabel();
        txtDeposit = new javax.swing.JTextField();
        btnKonfirmasiCheckIn = new javax.swing.JToggleButton();
        btnBatalkan = new javax.swing.JToggleButton();
        jPanel7 = new javax.swing.JPanel();
        jPanel8 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblBooking = new javax.swing.JTable();
        jLabel4 = new javax.swing.JLabel();
        txtCariIdBook = new javax.swing.JTextField();
        btnCari = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jButton7 = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();

        jTextField7.setText("jTextField5");

        jButton16.setText("jButton10");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jButton1.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        jButton1.setText("Check Out");
        jButton1.setToolTipText("");
        jButton1.setContentAreaFilled(false);
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 250, -1, 50));

        jPanel1.setBackground(new java.awt.Color(246, 241, 255));
        jPanel1.setOpaque(false);

        jPanel4.setBackground(new java.awt.Color(230, 236, 255));
        jPanel4.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Konfirmasi Data", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Arial", 1, 14))); // NOI18N

        jLabel3.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        jLabel3.setText("ID Book                  :");

        jLabel5.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        jLabel5.setText("Nama Tamu            :");

        jLabel6.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        jLabel6.setText("NIK                         :");

        jLabel7.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        jLabel7.setText("No. Handphone       :");

        jLabel8.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        jLabel8.setText("Tipe Kamar             :");

        jLabel9.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        jLabel9.setText("Tanggal Check-In    :");

        jLabel10.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        jLabel10.setText("Tanggal Check-Out  :");

        txtKonfirmasiIDBook.setEditable(false);

        txtNamaTamu.setEditable(false);

        txtNIK.setEditable(false);
        txtNIK.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNIKActionPerformed(evt);
            }
        });

        txtNoHP.setEditable(false);
        txtNoHP.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNoHPActionPerformed(evt);
            }
        });

        txtTipeKamar.setEditable(false);

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3)
                    .addComponent(jLabel5)
                    .addComponent(jLabel6)
                    .addComponent(jLabel7)
                    .addComponent(jLabel8)
                    .addComponent(jLabel9)
                    .addComponent(jLabel10))
                .addGap(19, 19, 19)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtTglCheckOut)
                    .addComponent(txtTglCheckIn)
                    .addComponent(txtTipeKamar)
                    .addComponent(txtNoHP)
                    .addComponent(txtNIK)
                    .addComponent(txtNamaTamu)
                    .addComponent(txtKonfirmasiIDBook))
                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel3))
                    .addComponent(txtKonfirmasiIDBook, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNamaTamu, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNIK, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNoHP, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtTipeKamar, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel8))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(txtTglCheckIn, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10)
                    .addComponent(txtTglCheckOut, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLabel12.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jLabel12.setText("Nomor Kamar  :");

        txtNomorKamar.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N

        jLabel13.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jLabel13.setText("Deposit   :");

        txtDeposit.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        txtDeposit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtDepositActionPerformed(evt);
            }
        });

        btnKonfirmasiCheckIn.setBackground(new java.awt.Color(51, 153, 0));
        btnKonfirmasiCheckIn.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnKonfirmasiCheckIn.setForeground(new java.awt.Color(255, 255, 255));
        btnKonfirmasiCheckIn.setText("Konfirmasi check-In");
        btnKonfirmasiCheckIn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKonfirmasiCheckInActionPerformed(evt);
            }
        });

        btnBatalkan.setBackground(new java.awt.Color(204, 0, 0));
        btnBatalkan.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnBatalkan.setForeground(new java.awt.Color(255, 255, 255));
        btnBatalkan.setText("Batalkan");
        btnBatalkan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBatalkanActionPerformed(evt);
            }
        });

        jPanel7.setBackground(new java.awt.Color(230, 236, 255));
        jPanel7.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Kamar Standard", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Arial", 1, 14))); // NOI18N
        jPanel7.setLayout(new java.awt.GridLayout(5, 5, 5, 5));

        jPanel8.setBackground(new java.awt.Color(230, 236, 255));
        jPanel8.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Kamar Deluxe", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Arial", 1, 14))); // NOI18N
        jPanel8.setLayout(new java.awt.GridLayout(5, 5, 5, 5));

        jPanel2.setBackground(new java.awt.Color(230, 236, 255));
        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Data Booking", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Arial", 1, 14))); // NOI18N
        jPanel2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel2MouseClicked(evt);
            }
        });

        tblBooking.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tblBooking.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "ID Book", "Nama Tamu", "Tipe Kamar", "Aksi"
            }
        ));
        tblBooking.setEnabled(false);
        tblBooking.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblBookingMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblBooking);

        jLabel4.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        jLabel4.setText("Cari ID    :");

        txtCariIdBook.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCariIdBookActionPerformed(evt);
            }
        });

        btnCari.setBackground(new java.awt.Color(51, 153, 255));
        btnCari.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        btnCari.setForeground(new java.awt.Color(255, 255, 255));
        btnCari.setText("Cari");
        btnCari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCariActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtCariIdBook, javax.swing.GroupLayout.PREFERRED_SIZE, 167, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnCari)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 473, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtCariIdBook, javax.swing.GroupLayout.DEFAULT_SIZE, 26, Short.MAX_VALUE)
                    .addComponent(jLabel4)
                    .addComponent(btnCari, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 198, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(btnKonfirmasiCheckIn)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnBatalkan, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jPanel7, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel12)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtNomorKamar, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(41, 41, 41)
                                .addComponent(jLabel13)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtDeposit, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 1, Short.MAX_VALUE)))
                        .addContainerGap(47, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(11, 11, 11)
                        .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, 483, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 22, Short.MAX_VALUE))
                    .addComponent(jPanel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnKonfirmasiCheckIn, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnBatalkan, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(42, 42, 42))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(3, 3, 3)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel12)
                            .addComponent(txtNomorKamar)
                            .addComponent(jLabel13)
                            .addComponent(txtDeposit, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 80, 1050, 640));

        jButton2.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setText("Check In");
        jButton2.setContentAreaFilled(false);
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 190, -1, 50));

        jButton3.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        jButton3.setText("Dashboard");
        jButton3.setContentAreaFilled(false);
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 70, -1, 50));

        jButton4.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        jButton4.setText("Pembayaran");
        jButton4.setContentAreaFilled(false);
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 310, -1, 50));

        jButton5.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        jButton5.setText("Manajemen");
        jButton5.setContentAreaFilled(false);
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 370, -1, 50));

        jButton6.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        jButton6.setText("Laporan Bulanan");
        jButton6.setContentAreaFilled(false);
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton6, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 430, -1, 50));

        jButton7.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        jButton7.setText("Booking Online");
        jButton7.setContentAreaFilled(false);
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton7, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 130, 140, 50));

        jLabel2.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("novaangelicas");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 20, 130, 30));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/projectakhirpab/Images/CheckIN - revsi.png"))); // NOI18N
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1280, 720));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        this.dispose();
new CheckOut().setVisible(true);
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here:
        this.dispose();
new CheckIn().setVisible(true);
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        // TODO add your handling code here:
        this.dispose();
new ManajemenKamar().setVisible(true);
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        // TODO add your handling code here:
        this.dispose();
new Laporan().setVisible(true); // Membuka halaman laporan bulanan
    }//GEN-LAST:event_jButton6ActionPerformed

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
        // TODO add your handling code here:
        this.dispose();
new BookingOnline().setVisible(true); // Pastikan nama class JFrame Anda sama
    }//GEN-LAST:event_jButton7ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        // TODO add your handling code here:
        this.dispose();
        new Pembayaran().setVisible(true);
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // TODO add your handling code here:
        this.dispose();
        new Dashboard().setVisible(true);
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jPanel2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel2MouseClicked
        // TODO add your handling code here:

        // Mendapatkan baris dan kolom yang diklik oleh user
        int baris = tblBooking.getSelectedRow();
        int kolom = tblBooking.getSelectedColumn();

        // Pastikan user mengklik kolom "Aksi" (Indeks kolom ke-3)
        if (kolom == 3) {
            // Ambil data ID Book dari kolom pertama (indeks 0) pada baris yang diklik
            String idBookTerpilih = tblBooking.getValueAt(baris, 0).toString();

            try {
                Connection conn = Koneksi.configDB();
                // Ambil data lengkap berdasarkan ID Book yang diklik
                String sql = "SELECT * FROM tb_booking WHERE id_book = ?";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setString(1, idBookTerpilih);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    // Set data ke textfield konfirmasi di bawah sesuai nama variabel form-mu
                    txtKonfirmasiIDBook.setText(rs.getString("id_book"));
                    txtNamaTamu.setText(rs.getString("nama_tamu"));
                    txtNIK.setText(rs.getString("nik"));
                    txtNoHP.setText(rs.getString("no_handphone"));
                    txtTipeKamar.setText(rs.getString("tipe_kamar"));
                    txtTglCheckIn.setText(rs.getString("tgl_checkin"));
                    txtTglCheckOut.setText(rs.getString("tgl_checkout"));
                   

                    // Fokuskan user untuk langsung memilih denah kamar di sebelah kanan
                    JOptionPane.showMessageDialog(this, "Data reservasi berhasil dimuat. Silakan pilih nomor kamar tersedia!");
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Gagal mengambil rincian data: " + e.getMessage());
            }
        }
    }//GEN-LAST:event_jPanel2MouseClicked

    private void tblBookingMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblBookingMouseClicked
        // TODO add your handling code here:

        // Ambil baris dan kolom berapa yang sedang diklik user di layar
        int baris = tblBooking.rowAtPoint(evt.getPoint());
        int kolom = tblBooking.columnAtPoint(evt.getPoint());

        // Indeks kolom dimulai dari 0 (ID Book=0, Nama=1, Tipe=2, Aksi=3)
        if (kolom == 3 && baris != -1) {
            // Ambil string ID Book dari kolom pertama (indeks 0) pada baris yang diklik
            String idBookTerpilih = tblBooking.getValueAt(baris, 0).toString();

            try {
                Connection conn = Koneksi.configDB();
                String sql = "SELECT * FROM tb_booking WHERE id_book = ?";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setString(1, idBookTerpilih);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    // Set data ke textfield konfirmasi di bawah (SESUAIKAN DENGAN NAMA VARIABEL KAMU YANG SUDAH TIDAK MERAH)
                    txtKonfirmasiIDBook.setText(rs.getString("id_book"));
                    txtNamaTamu.setText(rs.getString("nama_tamu"));
                    txtNIK.setText(rs.getString("nik"));
                    txtNoHP.setText(rs.getString("no_handphone"));
                    txtTipeKamar.setText(rs.getString("tipe_kamar"));
                    txtTglCheckIn.setText(rs.getString("tgl_checkin"));
                    txtTglCheckOut.setText(rs.getString("tgl_checkout"));
                   

                    JOptionPane.showMessageDialog(this, "Data reservasi " + idBookTerpilih + " berhasil dimuat!");
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Gagal memuat data ke form bawah: " + e.getMessage());
            }
        }

    }//GEN-LAST:event_tblBookingMouseClicked

    private void btnBatalkanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBatalkanActionPerformed
        // TODO add your handling code here:

        // Mengosongkan kembali seluruh teks field di halaman check-in
        txtCariIdBook.setText("");
        txtKonfirmasiIDBook.setText("");
        txtNamaTamu.setText("");
        txtNIK.setText("");
        txtNoHP.setText("");
        txtTipeKamar.setText("");
        txtTglCheckIn.setText("");
        txtTglCheckOut.setText("");
      
        txtNomorKamar.setText("");
        txtDeposit.setText("");
    }//GEN-LAST:event_btnBatalkanActionPerformed

    private void btnKonfirmasiCheckInActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKonfirmasiCheckInActionPerformed
        // TODO add your handling code here:      
                                                   
    // 🔴 UBAH BARIS INI: Pastikan mengambil dari txtKonfirmasiIDBook
    String idBook = txtKonfirmasiIDBook.getText().trim(); 
    String noKamar = txtNomorKamar.getText().trim(); 
    String deposit = txtDeposit.getText().trim(); 

    // Validasi: Mengecek apakah data di panel bawah masih ada yang kosong
    if (idBook.isEmpty() || noKamar.isEmpty() || deposit.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Silakan pilih data booking dari tabel dan tentukan nomor kamar terlebih dahulu!");
        return; 
    }

    try {
        Connection conn = Koneksi.configDB();
        
        // Query UPDATE status ke database
        String sqlUpdateBooking = "UPDATE tb_booking SET status_booking = 'Check-In', nomor_kamar = ?, deposit = ? WHERE id_book = ?";
        PreparedStatement psUpdate = conn.prepareStatement(sqlUpdateBooking);
        psUpdate.setString(1, noKamar);
        psUpdate.setString(2, deposit);
        psUpdate.setString(3, idBook); // idBook di sini bernilai dari txtKonfirmasiIDBook
        psUpdate.executeUpdate();

        String sqlUpdateKamar = "UPDATE tb_kamar SET status = 'Terisi' WHERE nomor_kamar = ?";
        PreparedStatement psKamar = conn.prepareStatement(sqlUpdateKamar);
        psKamar.setString(1, noKamar);
        psKamar.executeUpdate();

        JOptionPane.showMessageDialog(this, "Proses Check-In Berhasil!");

        // Refresh tabel dan denah kamar otomatis
        loadDataBooking();
        tampilkanDenahKamar();
        
        // Bersihkan form konfirmasi bawah setelah sukses
        txtKonfirmasiIDBook.setText("");
        txtNamaTamu.setText("");
        txtNomorKamar.setText("");
        txtDeposit.setText("");
        // ... bersihkan field lainnya jika ada ...

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Gagal konfirmasi check-in: " + e.getMessage());
    }

 

    }//GEN-LAST:event_btnKonfirmasiCheckInActionPerformed

    private void txtNoHPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNoHPActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNoHPActionPerformed

    private void txtNIKActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNIKActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNIKActionPerformed

    private void txtCariIdBookActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCariIdBookActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCariIdBookActionPerformed

    private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariActionPerformed
        // TODO add your handling code here:
        String keyword = txtCariIdBook.getText().trim();

        if (keyword.isEmpty()) {
            // Kalau kotak input kosong, tampilkan kembali semua data booking di tabel
            loadDataBooking();
        } else {
            // Kalau ada behaves teks, saring datanya HANYA di dalam tabel
            cariDataBooking(keyword);
        }
    }//GEN-LAST:event_btnCariActionPerformed

    private void txtDepositActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtDepositActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtDepositActionPerformed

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
            java.util.logging.Logger.getLogger(CheckIn.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(CheckIn.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(CheckIn.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(CheckIn.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new CheckIn().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JToggleButton btnBatalkan;
    private javax.swing.JButton btnCari;
    private javax.swing.JToggleButton btnKonfirmasiCheckIn;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton16;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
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
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField jTextField7;
    private javax.swing.JTable tblBooking;
    private javax.swing.JTextField txtCariIdBook;
    private javax.swing.JTextField txtDeposit;
    private javax.swing.JTextField txtKonfirmasiIDBook;
    private javax.swing.JTextField txtNIK;
    private javax.swing.JTextField txtNamaTamu;
    private javax.swing.JTextField txtNoHP;
    private javax.swing.JTextField txtNomorKamar;
    private javax.swing.JTextField txtTglCheckIn;
    private javax.swing.JTextField txtTglCheckOut;
    private javax.swing.JTextField txtTipeKamar;
    // End of variables declaration//GEN-END:variables
}
