/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package projectakhirpab;

/**
 *
 * @author Nova Angelica
 */


// --- BAGIAN IMPORT LIBRARY (Tepat di bawah package) ---
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.JOptionPane;

/**
 * @author user
 */
public class BookingOnline extends javax.swing.JFrame {

    public BookingOnline() {
        initComponents();
        
        txtHargaPerHari.setText("350000");
        txtJumlahHari.setText("0");
        txtBiayaTambahan.setText("0");
        txtTotalBayar.setText("0");
        
        
        
        // Membuat ID otomatis langsung terisi di txtIdBook saat halaman dibuka
        autoIDBook();
    }
    
    private void hitungHariOtomatis() {
    try {
        // Menggunakan nama variabel aslimu: dateCheckIn dan dateCheckOut
        if (dateCheckIn.getDate() != null && dateCheckOut.getDate() != null) {
            java.util.Date tglMasuk = dateCheckIn.getDate();
            java.util.Date tglKeluar = dateCheckOut.getDate();
            
            // Hitung selisih hari
            long diffInMillies = Math.abs(tglKeluar.getTime() - tglMasuk.getTime());
            long selisihHari = java.util.concurrent.TimeUnit.DAYS.convert(diffInMillies, java.util.concurrent.TimeUnit.MILLISECONDS);
            
            if (selisihHari == 0) {
                selisihHari = 1; 
            }
            
            // Menggunakan nama variabel aslimu: txtJumlahHari
            txtJumlahHari.setText(String.valueOf(selisihHari));
            
            // Panggil fungsi hitung total tagihan
            hitungTotalSemua();
        }
    } catch (Exception e) {
        System.out.println("Gagal hitung hari: " + e.getMessage());
    }
}

private void hitungTotalSemua() {
    try {
        // 1. Hitung total Layanan Tambahan dari Checkbox kamu
        int biayaTambahan = 0;
        if (chkSarapan.isSelected()) {
            biayaTambahan += 50000;
        }
        if (chkPenjemputan.isSelected()) {
            biayaTambahan += 150000;
        }
        if (chkAngkatBarang.isSelected()) {
            biayaTambahan += 100000;
        }
        
        // Menggunakan variabel aslimu: txtBiayaTambahan
        txtBiayaTambahan.setText(String.valueOf(biayaTambahan));
        
        // 2. Ambil nilai angka dari variabel aslimu
        int jumlahHari = txtJumlahHari.getText().isEmpty() ? 0 : Integer.parseInt(txtJumlahHari.getText());
        int hargaPerHari = txtHargaPerHari.getText().isEmpty() ? 0 : Integer.parseInt(txtHargaPerHari.getText());
        
        // 3. Rumus final
        int totalAkhir = (jumlahHari * hargaPerHari) + biayaTambahan;
        
        // Menggunakan variabel aslimu: txtTotalBayar
        txtTotalBayar.setText(String.valueOf(totalAkhir));
        
    } catch (Exception e) {
        txtTotalBayar.setText("0");
    }
}

    // --- BAGIAN FUNGSI PENDUKUNG (Tulis di bawah Constructor) ---
    private void autoIDBook() {
        try {
            Connection conn = Koneksi.configDB();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT id_book FROM tb_booking ORDER BY id_book DESC LIMIT 1");
            
            if (rs.next()) {
                String lastID = rs.getString("id_book"); 
                int idNum = Integer.parseInt(lastID.substring(2)) + 1; 
                txtIdBook.setText(String.format("BK%04d", idNum)); 
            } else {
                txtIdBook.setText("BK0001"); 
            }
        } catch (Exception e) {
            txtIdBook.setText("BK0001");
        }
    }

    private void hitungTotalEstimasi() {
        // Validasi agar sistem tidak menghitung jika salah satu tanggal belum dipilih admin
        if (dateCheckIn.getDate() == null || dateCheckOut.getDate() == null) {
            return;
        }

        try {
            // 1. Hitung Selisih Hari menggunakan JDateChooser
            long diffInMillies = Math.abs(dateCheckOut.getDate().getTime() - dateCheckIn.getDate().getTime());
            long diffInDays = java.util.concurrent.TimeUnit.DAYS.convert(diffInMillies, java.util.concurrent.TimeUnit.MILLISECONDS);
            
            if (diffInDays == 0) diffInDays = 1; 
            txtJumlahHari.setText(String.valueOf(diffInDays));

            // 2. Tentukan Harga per Hari berdasarkan pilihan ComboBox
            int hargaPerHari = 0;
            if (cmbTipeKamar.getSelectedItem().toString().equalsIgnoreCase("Standard")) {
                hargaPerHari = 350000; 
            } else if (cmbTipeKamar.getSelectedItem().toString().equalsIgnoreCase("Deluxe")) {
                hargaPerHari = 600000;
            }
            txtHargaPerHari.setText(String.valueOf(hargaPerHari));

            // 3. Hitung Akumulasi Biaya Tambahan dari CheckBox Layanan yang aktif
            int biayaTambahan = 0;
            if (chkSarapan.isSelected()) biayaTambahan += 50000;
            if (chkPenjemputan.isSelected()) biayaTambahan += 150000;
            if (chkAngkatBarang.isSelected()) biayaTambahan += 100000;
            txtBiayaTambahan.setText(String.valueOf(biayaTambahan));

            // 4. Hitung Total Bayar menggunakan Rumus: (Hari x Harga) + Tambahan
            long totalAkhir = (diffInDays * hargaPerHari) + biayaTambahan;
            txtTotalBayar.setText(String.valueOf(totalAkhir));
            
        } catch (Exception e) {
            System.out.println("Menunggu kelengkapan input tanggal...");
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

        jTextField7 = new javax.swing.JTextField();
        btnNavCheckOut = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        txtIdBook = new javax.swing.JTextField();
        jLabel13 = new javax.swing.JLabel();
        txtNamaTamu = new javax.swing.JTextField();
        txtNik = new javax.swing.JTextField();
        txtNoHp = new javax.swing.JTextField();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        cmbTipeKamar = new javax.swing.JComboBox<>();
        dateCheckIn = new com.toedter.calendar.JDateChooser();
        dateCheckOut = new com.toedter.calendar.JDateChooser();
        txtJumlahTamu = new javax.swing.JTextField();
        jPanel5 = new javax.swing.JPanel();
        chkSarapan = new javax.swing.JCheckBox();
        chkAngkatBarang = new javax.swing.JCheckBox();
        chkPenjemputan = new javax.swing.JCheckBox();
        jPanel4 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        txtJumlahHari = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        txtHargaPerHari = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        txtBiayaTambahan = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        txtTotalBayar = new javax.swing.JTextField();
        btnSimpanReservasi = new javax.swing.JButton();
        btnBatalkan = new javax.swing.JButton();
        btnNavCheckIn = new javax.swing.JButton();
        btnNavDashboard = new javax.swing.JButton();
        btnNavPembayaran = new javax.swing.JButton();
        btnNavManajemen = new javax.swing.JButton();
        btnNavLaporan = new javax.swing.JButton();
        btnNavBooking = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();

        jTextField7.setText("jTextField5");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnNavCheckOut.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        btnNavCheckOut.setText("Check Out");
        btnNavCheckOut.setContentAreaFilled(false);
        btnNavCheckOut.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNavCheckOutActionPerformed(evt);
            }
        });
        getContentPane().add(btnNavCheckOut, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 250, -1, 50));

        jPanel1.setBackground(new java.awt.Color(246, 241, 255));
        jPanel1.setOpaque(false);

        jPanel2.setBackground(new java.awt.Color(230, 236, 255));
        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Informasi Tamu", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Arial", 1, 20))); // NOI18N

        jLabel2.setFont(new java.awt.Font("Arial", 0, 20)); // NOI18N
        jLabel2.setText("ID Book");

        jLabel13.setFont(new java.awt.Font("Arial", 0, 20)); // NOI18N
        jLabel13.setText("Nama");

        txtNamaTamu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNamaTamuActionPerformed(evt);
            }
        });

        jLabel14.setFont(new java.awt.Font("Arial", 0, 20)); // NOI18N
        jLabel14.setText("NIK");

        jLabel15.setFont(new java.awt.Font("Arial", 0, 20)); // NOI18N
        jLabel15.setText("No. Handphone");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtIdBook, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtNamaTamu, javax.swing.GroupLayout.PREFERRED_SIZE, 321, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel13))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 15, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtNik, javax.swing.GroupLayout.PREFERRED_SIZE, 212, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel14))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtNoHp, javax.swing.GroupLayout.PREFERRED_SIZE, 216, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel15))
                .addGap(16, 16, 16))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jLabel13)
                    .addComponent(jLabel14)
                    .addComponent(jLabel15))
                .addGap(2, 2, 2)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtIdBook, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNamaTamu, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNoHp, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNik, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(19, Short.MAX_VALUE))
        );

        jPanel3.setBackground(new java.awt.Color(230, 236, 255));
        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Tipe Kamar", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Arial", 1, 20))); // NOI18N

        jLabel3.setFont(new java.awt.Font("Arial", 0, 20)); // NOI18N
        jLabel3.setText("Tipe Kamar");

        jLabel16.setFont(new java.awt.Font("Arial", 0, 20)); // NOI18N
        jLabel16.setText("Check-In");

        jLabel17.setFont(new java.awt.Font("Arial", 0, 20)); // NOI18N
        jLabel17.setText("Check-Out");

        jLabel18.setFont(new java.awt.Font("Arial", 0, 20)); // NOI18N
        jLabel18.setText("Jumlah Tamu");

        cmbTipeKamar.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Standard", "Deluxe" }));
        cmbTipeKamar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbTipeKamarActionPerformed(evt);
            }
        });

        dateCheckIn.addPropertyChangeListener(new java.beans.PropertyChangeListener() {
            public void propertyChange(java.beans.PropertyChangeEvent evt) {
                dateCheckInPropertyChange(evt);
            }
        });

        dateCheckOut.addPropertyChangeListener(new java.beans.PropertyChangeListener() {
            public void propertyChange(java.beans.PropertyChangeEvent evt) {
                dateCheckOutPropertyChange(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3)
                    .addComponent(cmbTipeKamar, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(40, 40, 40)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel16)
                    .addComponent(dateCheckIn, javax.swing.GroupLayout.PREFERRED_SIZE, 215, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(dateCheckOut, javax.swing.GroupLayout.PREFERRED_SIZE, 214, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel17))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel18)
                    .addComponent(txtJumlahTamu, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(17, 17, 17))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(jLabel16)
                            .addComponent(jLabel18)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel17)))
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(2, 2, 2)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(cmbTipeKamar, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(dateCheckIn, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtJumlahTamu)
                            .addComponent(dateCheckOut, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap(20, Short.MAX_VALUE))
        );

        jPanel5.setBackground(new java.awt.Color(230, 236, 255));
        jPanel5.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Layanan Tambahan", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Arial", 1, 20))); // NOI18N

        chkSarapan.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        chkSarapan.setText("Sarapan (Rp50.000)");
        chkSarapan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chkSarapanActionPerformed(evt);
            }
        });

        chkAngkatBarang.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        chkAngkatBarang.setText("Angkat Barang(Rp100.000)");
        chkAngkatBarang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chkAngkatBarangActionPerformed(evt);
            }
        });

        chkPenjemputan.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        chkPenjemputan.setText("Penjemputan Bandaran (Rp150.000)");
        chkPenjemputan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chkPenjemputanActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(chkSarapan)
                .addGap(105, 105, 105)
                .addComponent(chkPenjemputan)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(chkAngkatBarang)
                .addGap(23, 23, 23))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(chkSarapan, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(chkAngkatBarang, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(chkPenjemputan, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(19, Short.MAX_VALUE))
        );

        jPanel4.setBackground(new java.awt.Color(230, 236, 255));
        jPanel4.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Estimasi Pembayaran", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Arial", 1, 20))); // NOI18N

        jLabel5.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        jLabel5.setText("Jumlah hari :");

        txtJumlahHari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtJumlahHariActionPerformed(evt);
            }
        });

        jLabel6.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        jLabel6.setText("Biaya Tambahan :");

        txtHargaPerHari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtHargaPerHariActionPerformed(evt);
            }
        });

        jLabel7.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        jLabel7.setText("Harga/Hari :");

        txtBiayaTambahan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtBiayaTambahanActionPerformed(evt);
            }
        });

        jLabel8.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        jLabel8.setText("Total :");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtJumlahHari, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel7)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtHargaPerHari, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtBiayaTambahan, javax.swing.GroupLayout.PREFERRED_SIZE, 143, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtTotalBayar, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(txtJumlahHari, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtHargaPerHari)
                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtBiayaTambahan)
                        .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtTotalBayar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18))
        );

        btnSimpanReservasi.setBackground(new java.awt.Color(0, 153, 0));
        btnSimpanReservasi.setForeground(new java.awt.Color(255, 255, 255));
        btnSimpanReservasi.setText("Simpan Reservasi");
        btnSimpanReservasi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSimpanReservasiActionPerformed(evt);
            }
        });

        btnBatalkan.setBackground(new java.awt.Color(255, 51, 51));
        btnBatalkan.setForeground(new java.awt.Color(255, 255, 255));
        btnBatalkan.setText("Batalkan/Clear");
        btnBatalkan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBatalkanActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(btnSimpanReservasi, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnBatalkan, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(48, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSimpanReservasi, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnBatalkan, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(93, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 80, 1050, 640));

        btnNavCheckIn.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        btnNavCheckIn.setText("Check In");
        btnNavCheckIn.setContentAreaFilled(false);
        btnNavCheckIn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNavCheckInActionPerformed(evt);
            }
        });
        getContentPane().add(btnNavCheckIn, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 190, -1, 50));

        btnNavDashboard.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        btnNavDashboard.setText("Dashboard");
        btnNavDashboard.setContentAreaFilled(false);
        btnNavDashboard.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNavDashboardActionPerformed(evt);
            }
        });
        getContentPane().add(btnNavDashboard, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 70, -1, 50));

        btnNavPembayaran.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        btnNavPembayaran.setText("Pembayaran");
        btnNavPembayaran.setContentAreaFilled(false);
        btnNavPembayaran.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNavPembayaranActionPerformed(evt);
            }
        });
        getContentPane().add(btnNavPembayaran, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 310, -1, 50));

        btnNavManajemen.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        btnNavManajemen.setText("Manajemen");
        btnNavManajemen.setContentAreaFilled(false);
        btnNavManajemen.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNavManajemenActionPerformed(evt);
            }
        });
        getContentPane().add(btnNavManajemen, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 370, -1, 50));

        btnNavLaporan.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        btnNavLaporan.setText("Laporan Bulanan");
        btnNavLaporan.setContentAreaFilled(false);
        btnNavLaporan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNavLaporanActionPerformed(evt);
            }
        });
        getContentPane().add(btnNavLaporan, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 430, -1, 50));

        btnNavBooking.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        btnNavBooking.setForeground(new java.awt.Color(255, 255, 255));
        btnNavBooking.setText("Booking Online");
        btnNavBooking.setContentAreaFilled(false);
        btnNavBooking.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNavBookingActionPerformed(evt);
            }
        });
        getContentPane().add(btnNavBooking, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 130, 140, 50));

        jLabel1.setFont(new java.awt.Font("Arial", 0, 16)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("novaangelicas");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 20, 130, 30));

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/projectakhirpab/Images/Booking - revisi.png"))); // NOI18N
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, 720));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void chkSarapanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chkSarapanActionPerformed
        // TODO add your handling code here:
        hitungTotalSemua();
    }//GEN-LAST:event_chkSarapanActionPerformed

    private void chkPenjemputanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chkPenjemputanActionPerformed
        // TODO add your handling code here:
        hitungTotalSemua();
    }//GEN-LAST:event_chkPenjemputanActionPerformed

    private void chkAngkatBarangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chkAngkatBarangActionPerformed
        // TODO add your handling code here:
        hitungTotalSemua();
    }//GEN-LAST:event_chkAngkatBarangActionPerformed

    private void btnNavCheckOutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNavCheckOutActionPerformed
        // TODO add your handling code here:
        this.dispose();
new CheckOut().setVisible(true);
    }//GEN-LAST:event_btnNavCheckOutActionPerformed

    private void btnNavCheckInActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNavCheckInActionPerformed
        // TODO add your handling code here:
        this.dispose();
new CheckIn().setVisible(true);
    }//GEN-LAST:event_btnNavCheckInActionPerformed

    private void btnNavDashboardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNavDashboardActionPerformed
        // TODO add your handling code here:
        this.dispose();
new Dashboard().setVisible(true);
    }//GEN-LAST:event_btnNavDashboardActionPerformed

    private void btnNavPembayaranActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNavPembayaranActionPerformed
        // TODO add your handling code here:
        this.dispose();
new Pembayaran().setVisible(true);
    }//GEN-LAST:event_btnNavPembayaranActionPerformed

    private void btnNavManajemenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNavManajemenActionPerformed
        // TODO add your handling code here:
        this.dispose();
new ManajemenKamar().setVisible(true);
    }//GEN-LAST:event_btnNavManajemenActionPerformed

    private void btnNavLaporanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNavLaporanActionPerformed
        // TODO add your handling code here:
        this.dispose();
new Laporan().setVisible(true); // Membuka halaman laporan bulanan
    }//GEN-LAST:event_btnNavLaporanActionPerformed

    private void btnNavBookingActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNavBookingActionPerformed
        // TODO add your handling code here:
        this.dispose();
new BookingOnline().setVisible(true); // Pastikan nama class JFrame Anda sama
    }//GEN-LAST:event_btnNavBookingActionPerformed

    private void txtHargaPerHariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtHargaPerHariActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtHargaPerHariActionPerformed

    private void txtJumlahHariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtJumlahHariActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtJumlahHariActionPerformed

    private void txtBiayaTambahanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtBiayaTambahanActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtBiayaTambahanActionPerformed

    private void txtNamaTamuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNamaTamuActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNamaTamuActionPerformed

    private void btnSimpanReservasiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanReservasiActionPerformed
        // TODO add your handling code here:
        
        {                                                  
    // Validasi input data wajib pelanggan
    if (txtNamaTamu.getText().trim().isEmpty() || txtNik.getText().trim().isEmpty() || txtNoHp.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Mohon lengkapi data Nama, NIK, dan No Handphone Tamu!");
        return;
    }
    if (dateCheckIn.getDate() == null || dateCheckOut.getDate() == null) {
        JOptionPane.showMessageDialog(this, "Silakan pilih Tanggal Check-In dan Check-Out terlebih dahulu!");
        return;
    }

    try {
        Connection conn = Koneksi.configDB();
        // SINKRONISASI: Kolom jumlah_tamu dihapus dari query INSERT di bawah ini
        String sql = "INSERT INTO tb_booking (id_book, nama_tamu, nik, no_handphone, tipe_kamar, tgl_checkin, tgl_checkout, jumlah_hari, biaya_tambahan, total_estimasi, status_booking) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, 'Pending')";
        PreparedStatement ps = conn.prepareStatement(sql);
        
        // Format penanggalan Java ke format DATE standar MySQL (YYYY-MM-DD)
        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd");
        String tglCheckIn = sdf.format(dateCheckIn.getDate());
        String tglCheckOut = sdf.format(dateCheckOut.getDate());

        ps.setString(1, txtIdBook.getText());
        ps.setString(2, txtNamaTamu.getText());
        ps.setString(3, txtNik.getText());
        ps.setString(4, txtNoHp.getText());
        ps.setString(5, cmbTipeKamar.getSelectedItem().toString());
        ps.setString(6, tglCheckIn);
        ps.setString(7, tglCheckOut);
        // Mapping index diurutkan ulang karena jumlah_tamu ditiadakan
        ps.setInt(8, Integer.parseInt(txtJumlahHari.getText()));
        ps.setInt(9, Integer.parseInt(txtBiayaTambahan.getText()));
        ps.setInt(10, Integer.parseInt(txtTotalBayar.getText()));
        
        ps.executeUpdate();
        JOptionPane.showMessageDialog(this, "Reservasi Booking Kamar Berhasil Tersimpan!");
        
        // Bersihkan seluruh form inputan otomatis setelah data masuk
        btnBatalkanActionPerformed(evt);
        
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Gagal Melakukan Booking: " + e.getMessage());
    }
}
    
    }//GEN-LAST:event_btnSimpanReservasiActionPerformed

    private void btnBatalkanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBatalkanActionPerformed
        // TODO add your handling code here:
                                                    
    txtNamaTamu.setText("");
    txtNik.setText("");
    txtNoHp.setText("");
    txtJumlahTamu.setText("");
    cmbTipeKamar.setSelectedIndex(0);
    dateCheckIn.setDate(null);
    dateCheckOut.setDate(null);
    chkSarapan.setSelected(false);
    chkPenjemputan.setSelected(false);
    chkAngkatBarang.setSelected(false);
    txtJumlahHari.setText("");
    txtHargaPerHari.setText("");
    txtBiayaTambahan.setText("");
    txtTotalBayar.setText("");
    
    // Refresh & buatkan ID baru lagi secara otomatis
    autoIDBook();

    }//GEN-LAST:event_btnBatalkanActionPerformed

    private void dateCheckInPropertyChange(java.beans.PropertyChangeEvent evt) {//GEN-FIRST:event_dateCheckInPropertyChange
        // TODO add your handling code here:
        hitungHariOtomatis();
    }//GEN-LAST:event_dateCheckInPropertyChange

    private void cmbTipeKamarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbTipeKamarActionPerformed
        // TODO add your handling code here:
        String tipe = cmbTipeKamar.getSelectedItem().toString();
    if (tipe.equals("Standard")) {
        txtHargaPerHari.setText("350000");
    } else if (tipe.equals("Deluxe")) {
        txtHargaPerHari.setText("600000");
    }
    
    // Hitung ulang total pembayaran
    hitungTotalSemua();
    }//GEN-LAST:event_cmbTipeKamarActionPerformed

    private void dateCheckOutPropertyChange(java.beans.PropertyChangeEvent evt) {//GEN-FIRST:event_dateCheckOutPropertyChange
        // TODO add your handling code here:
        hitungHariOtomatis();
    }//GEN-LAST:event_dateCheckOutPropertyChange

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
            java.util.logging.Logger.getLogger(BookingOnline.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(BookingOnline.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(BookingOnline.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(BookingOnline.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new BookingOnline().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBatalkan;
    private javax.swing.JButton btnNavBooking;
    private javax.swing.JButton btnNavCheckIn;
    private javax.swing.JButton btnNavCheckOut;
    private javax.swing.JButton btnNavDashboard;
    private javax.swing.JButton btnNavLaporan;
    private javax.swing.JButton btnNavManajemen;
    private javax.swing.JButton btnNavPembayaran;
    private javax.swing.JButton btnSimpanReservasi;
    private javax.swing.JCheckBox chkAngkatBarang;
    private javax.swing.JCheckBox chkPenjemputan;
    private javax.swing.JCheckBox chkSarapan;
    private javax.swing.JComboBox<String> cmbTipeKamar;
    private com.toedter.calendar.JDateChooser dateCheckIn;
    private com.toedter.calendar.JDateChooser dateCheckOut;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JTextField jTextField7;
    private javax.swing.JTextField txtBiayaTambahan;
    private javax.swing.JTextField txtHargaPerHari;
    private javax.swing.JTextField txtIdBook;
    private javax.swing.JTextField txtJumlahHari;
    private javax.swing.JTextField txtJumlahTamu;
    private javax.swing.JTextField txtNamaTamu;
    private javax.swing.JTextField txtNik;
    private javax.swing.JTextField txtNoHp;
    private javax.swing.JTextField txtTotalBayar;
    // End of variables declaration//GEN-END:variables
}
