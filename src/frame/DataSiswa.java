package frame;

import crud.logicCrud;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 * Frame untuk mengelola Data Siswa: tambah, ubah, hapus, dan cari.
 * Klik satu baris di tabel, maka semua isiannya muncul di kolom isian
 * sehingga bisa langsung diubah (tombol Ubah) atau dihapus (tombol Hapus).
 * Tombol Kembali (atau tombol X) menutup frame ini dan menampilkan
 * Menu Utama lagi tanpa perlu run ulang.
 */
public class DataSiswa extends javax.swing.JFrame {

    private final MenuUtama menu;
    private final logicCrud crud;
    private javax.swing.Timer timerStatus;

    // true kalau ada baris tabel yang sedang dipilih (isiannya sedang ditampilkan di form)
    private boolean adaDipilih = false;

    public DataSiswa(MenuUtama menu, logicCrud crud) {
        this.menu = menu;
        this.crud = crud;
        initComponents();

        // pesan status hilang sendiri setelah 3 detik
        timerStatus = new javax.swing.Timer(3000, e -> lblStatus.setText(""));
        timerStatus.setRepeats(false);

        // tombol X pada jendela ini sama dengan tombol Kembali
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                kembali();
            }
        });

        setSize(1000, 650);
        setLocationRelativeTo(menu);
        bersihForm();
        tampilData();
    }

    // Tutup frame ini, lalu tampilkan Menu Utama lagi.
    private void kembali() {
        menu.setVisible(true);
        menu.toFront();
        dispose();
    }

    private void tampilData() {
        TabelUtil.tampil(tblSiswa, crud.tampilSiswa(), 0.5, 2, 1.2, 2, 2, 2.5, 1.5);
    }

    private void bersihForm() {
        txtId.setText("");
        txtNama.setText("");
        cmbJk.setSelectedIndex(0);
        txtTtl.setText("");
        txtOrtu.setText("");
        txtAlamat.setText("");
        txtTelp.setText("");
        adaDipilih = false;
        tblSiswa.clearSelection();
    }

    private void tampilStatus(String pesan) {
        lblStatus.setText(pesan);
        timerStatus.restart();
    }

    // true kalau ada isian wajib yang masih kosong atau tidak sesuai
    private boolean isianKosong() {
        if (txtNama.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama Lengkap wajib diisi");
            txtNama.requestFocus();
            return true;
        }
        if (txtTtl.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Tempat Tanggal Lahir wajib diisi");
            txtTtl.requestFocus();
            return true;
        }
        if (!txtTelp.getText().trim().isEmpty() && !txtTelp.getText().trim().matches("[0-9+]{5,20}")) {
            JOptionPane.showMessageDialog(this, "No. Telepon hanya berisi angka (5-20 digit)");
            txtTelp.requestFocus();
            return true;
        }
        return false;
    }

    // true kalau belum ada baris yang diklik (dipakai tombol Ubah dan Hapus)
    private boolean belumPilihData() {
        if (!adaDipilih) {
            JOptionPane.showMessageDialog(this, "Klik dulu data di tabel");
            return true;
        }
        return false;
    }

    // isi sel pada baris yang diklik, dicari lewat nama kolomnya
    private String ambil(int baris, String kolom) {
        javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) tblSiswa.getModel();
        int k = model.findColumn(kolom);
        if (k == -1) {
            return "";
        }
        Object isi = model.getValueAt(tblSiswa.convertRowIndexToModel(baris), k);
        return isi == null ? "" : isi.toString();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabelJudul = new javax.swing.JLabel();
        jLabelInfo = new javax.swing.JLabel();
        btnKembali = new javax.swing.JButton();
        lblId = new javax.swing.JLabel();
        txtId = new javax.swing.JTextField();
        lblNama = new javax.swing.JLabel();
        txtNama = new javax.swing.JTextField();
        lblJk = new javax.swing.JLabel();
        cmbJk = new javax.swing.JComboBox<>();
        lblTtl = new javax.swing.JLabel();
        txtTtl = new javax.swing.JTextField();
        lblOrtu = new javax.swing.JLabel();
        txtOrtu = new javax.swing.JTextField();
        lblAlamat = new javax.swing.JLabel();
        txtAlamat = new javax.swing.JTextField();
        lblTelp = new javax.swing.JLabel();
        txtTelp = new javax.swing.JTextField();
        btnSimpan = new javax.swing.JButton();
        btnUbah = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        btnBersih = new javax.swing.JButton();
        lblStatus = new javax.swing.JLabel();
        lblCari = new javax.swing.JLabel();
        txtCari = new javax.swing.JTextField();
        btnCari = new javax.swing.JButton();
        btnRefresh = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblSiswa = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setTitle("Data Siswa - Sistem Informasi Akademik TK Nurus Sholihah");

        jLabelJudul.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabelJudul.setText("Data Siswa");

        jLabelInfo.setText("Isi form lalu tekan Simpan untuk data baru. Klik baris tabel untuk mengubah atau menghapus.");

        btnKembali.setText("Kembali");
        btnKembali.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKembaliActionPerformed(evt);
            }
        });

        lblId.setText("ID");

        txtId.setEditable(false);

        lblNama.setText("Nama Lengkap");


        lblJk.setText("Jenis Kelamin");

        cmbJk.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Laki-Laki", "Perempuan" }));

        lblTtl.setText("Tempat Tanggal Lahir");


        lblOrtu.setText("Nama Orang Tua / Wali");


        lblAlamat.setText("Alamat");


        lblTelp.setText("No. Telepon");


        btnSimpan.setText("Simpan");
        btnSimpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSimpanActionPerformed(evt);
            }
        });

        btnUbah.setText("Ubah");
        btnUbah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUbahActionPerformed(evt);
            }
        });

        btnHapus.setText("Hapus");
        btnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHapusActionPerformed(evt);
            }
        });

        btnBersih.setText("Bersih");
        btnBersih.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBersihActionPerformed(evt);
            }
        });

        lblStatus.setForeground(new java.awt.Color(46, 125, 50));

        lblCari.setText("Cari");

        txtCari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCariActionPerformed(evt);
            }
        });

        btnCari.setText("Cari");
        btnCari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCariActionPerformed(evt);
            }
        });

        btnRefresh.setText("Refresh");
        btnRefresh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRefreshActionPerformed(evt);
            }
        });

        tblSiswa.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblSiswaMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblSiswa);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabelJudul)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnKembali))
                    .addComponent(jLabelInfo)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblId)
                            .addComponent(lblNama)
                            .addComponent(lblJk)
                            .addComponent(lblTtl)
                            .addComponent(lblOrtu)
                            .addComponent(lblAlamat)
                            .addComponent(lblTelp))
                        .addGap(12, 12, 12)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtNama, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmbJk, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtTtl, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtOrtu, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtAlamat, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtTelp, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnSimpan)
                        .addGap(8, 8, 8)
                        .addComponent(btnUbah)
                        .addGap(8, 8, 8)
                        .addComponent(btnHapus)
                        .addGap(8, 8, 8)
                        .addComponent(btnBersih)
                        .addGap(16, 16, 16)
                        .addComponent(lblStatus))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblCari)
                        .addGap(8, 8, 8)
                        .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btnCari)
                        .addGap(8, 8, 8)
                        .addComponent(btnRefresh))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 860, Short.MAX_VALUE))
                .addGap(24, 24, 24))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelJudul)
                    .addComponent(btnKembali))
                .addGap(4, 4, 4)
                .addComponent(jLabelInfo)
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblId)
                    .addComponent(txtId))
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNama)
                    .addComponent(txtNama))
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblJk)
                    .addComponent(cmbJk))
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTtl)
                    .addComponent(txtTtl))
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblOrtu)
                    .addComponent(txtOrtu))
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblAlamat)
                    .addComponent(txtAlamat))
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTelp)
                    .addComponent(txtTelp))
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSimpan)
                    .addComponent(btnUbah)
                    .addComponent(btnHapus)
                    .addComponent(btnBersih)
                    .addComponent(lblStatus))
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCari)
                    .addComponent(txtCari)
                    .addComponent(btnCari)
                    .addComponent(btnRefresh))
                .addGap(16, 16, 16)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
                .addGap(24, 24, 24))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnKembaliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKembaliActionPerformed
        kembali();
    }//GEN-LAST:event_btnKembaliActionPerformed

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
        if (adaDipilih) {
            JOptionPane.showMessageDialog(this, "Data ini sudah ada di tabel. Tekan Bersih dulu untuk menambah data baru, atau Ubah untuk mengubahnya");
            return;
        }
        if (isianKosong()) {
            return;
        }
        String nama = txtNama.getText().trim();
        if (crud.simpanSiswa(txtNama.getText().trim(), (String) cmbJk.getSelectedItem(), txtTtl.getText().trim(), txtOrtu.getText().trim(), txtAlamat.getText().trim(), txtTelp.getText().trim())) {
            tampilData();
            bersihForm();
            tampilStatus("Data \"" + nama + "\" tersimpan");
        }
    }//GEN-LAST:event_btnSimpanActionPerformed

    private void btnUbahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUbahActionPerformed
        if (belumPilihData() || isianKosong()) {
            return;
        }
        String nama = txtNama.getText().trim();
        if (crud.ubahSiswa(Integer.parseInt(txtId.getText().trim()), txtNama.getText().trim(), (String) cmbJk.getSelectedItem(), txtTtl.getText().trim(), txtOrtu.getText().trim(), txtAlamat.getText().trim(), txtTelp.getText().trim())) {
            tampilData();
            bersihForm();
            tampilStatus("Data \"" + nama + "\" diubah");
        }
    }//GEN-LAST:event_btnUbahActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
        if (belumPilihData()) {
            return;
        }
        String nama = txtNama.getText().trim();
        int jawab = JOptionPane.showConfirmDialog(this,
                "Yakin hapus \"" + nama + "\"?" + "\nAbsensi, nilai, dan SPP siswa ini juga ikut terhapus.",
                "Konfirmasi hapus", JOptionPane.YES_NO_OPTION);
        if (jawab == JOptionPane.YES_OPTION) {
            if (crud.hapusSiswa(Integer.parseInt(txtId.getText().trim()))) {
                tampilData();
                bersihForm();
                tampilStatus("Data \"" + nama + "\" dihapus");
            }
        }
    }//GEN-LAST:event_btnHapusActionPerformed

    private void btnBersihActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBersihActionPerformed
        bersihForm();
        txtNama.requestFocus();
    }//GEN-LAST:event_btnBersihActionPerformed

    private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariActionPerformed
        String kata = txtCari.getText().trim();
        DefaultTableModel hasil = crud.cariSiswa(kata);
        TabelUtil.tampil(tblSiswa, hasil, 0.5, 2, 1.2, 2, 2, 2.5, 1.5);
        if (hasil.getRowCount() == 0 && !kata.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Data \"" + kata + "\" tidak ditemukan");
        }
    }//GEN-LAST:event_btnCariActionPerformed

    private void btnRefreshActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefreshActionPerformed
        txtCari.setText("");
        tampilData();
        bersihForm();
    }//GEN-LAST:event_btnRefreshActionPerformed

    private void tblSiswaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblSiswaMouseClicked
        int baris = tblSiswa.getSelectedRow();
        if (baris == -1) {
            return;
        }
        txtId.setText(ambil(baris, "ID"));
        txtNama.setText(ambil(baris, "Nama Lengkap"));
        cmbJk.setSelectedItem(ambil(baris, "Jenis Kelamin"));
        txtTtl.setText(ambil(baris, "Tempat Tanggal Lahir"));
        txtOrtu.setText(ambil(baris, "Nama Orang Tua / Wali"));
        txtAlamat.setText(ambil(baris, "Alamat"));
        txtTelp.setText(ambil(baris, "No. Telepon"));
        adaDipilih = true;
    }//GEN-LAST:event_tblSiswaMouseClicked

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBersih;
    private javax.swing.JButton btnCari;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnKembali;
    private javax.swing.JButton btnRefresh;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JButton btnUbah;
    private javax.swing.JComboBox<String> cmbJk;
    private javax.swing.JLabel jLabelInfo;
    private javax.swing.JLabel jLabelJudul;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblAlamat;
    private javax.swing.JLabel lblCari;
    private javax.swing.JLabel lblId;
    private javax.swing.JLabel lblJk;
    private javax.swing.JLabel lblNama;
    private javax.swing.JLabel lblOrtu;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JLabel lblTelp;
    private javax.swing.JLabel lblTtl;
    private javax.swing.JTable tblSiswa;
    private javax.swing.JTextField txtAlamat;
    private javax.swing.JTextField txtCari;
    private javax.swing.JTextField txtId;
    private javax.swing.JTextField txtNama;
    private javax.swing.JTextField txtOrtu;
    private javax.swing.JTextField txtTelp;
    private javax.swing.JTextField txtTtl;
    // End of variables declaration//GEN-END:variables
}
