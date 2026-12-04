package frame;

import crud.logicCrud;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 * Frame untuk mengelola Data Absensi: tambah, ubah, hapus, dan cari.
 * Klik satu baris di tabel, maka semua isiannya muncul di kolom isian
 * sehingga bisa langsung diubah (tombol Ubah) atau dihapus (tombol Hapus).
 * Tombol Kembali (atau tombol X) menutup frame ini dan menampilkan
 * Menu Utama lagi tanpa perlu run ulang.
 */
public class DataAbsensi extends javax.swing.JFrame {

    private final MenuUtama menu;
    private final logicCrud crud;
    private javax.swing.Timer timerStatus;

    // true kalau ada baris tabel yang sedang dipilih (isiannya sedang ditampilkan di form)
    private boolean adaDipilih = false;

    public DataAbsensi(MenuUtama menu, logicCrud crud) {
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
        TabelUtil.tampil(tblAbsen, crud.tampilAbsen(), 0.5, 0.8, 2, 1, 1.2, 3);
    }

    private void bersihForm() {
        txtId.setText("");
        txtIdSiswa.setText("");
        txtNama.setText("");
        txtHadir.setText("");
        txtTidak.setText("");
        txtKet.setText("");
        adaDipilih = false;
        tblAbsen.clearSelection();
    }

    private void tampilStatus(String pesan) {
        lblStatus.setText(pesan);
        timerStatus.restart();
    }

    // true kalau ada isian wajib yang masih kosong atau tidak sesuai
    private boolean isianKosong() {
        if (txtIdSiswa.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "ID Siswa wajib diisi");
            txtIdSiswa.requestFocus();
            return true;
        }
        if (!txtIdSiswa.getText().trim().matches("\\d{1,9}")) {
            JOptionPane.showMessageDialog(this, "ID Siswa harus berupa angka");
            txtIdSiswa.requestFocus();
            return true;
        }
        isiNamaSiswa();
        if (txtNama.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "ID Siswa tidak ditemukan, simpan dulu di data Siswa");
            txtIdSiswa.requestFocus();
            return true;
        }
        if (txtHadir.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Jumlah Hadir wajib diisi");
            txtHadir.requestFocus();
            return true;
        }
        if (!txtHadir.getText().trim().matches("\\d{1,9}")) {
            JOptionPane.showMessageDialog(this, "Jumlah Hadir harus berupa angka");
            txtHadir.requestFocus();
            return true;
        }
        if (txtTidak.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Jumlah Tidak Hadir wajib diisi");
            txtTidak.requestFocus();
            return true;
        }
        if (!txtTidak.getText().trim().matches("\\d{1,9}")) {
            JOptionPane.showMessageDialog(this, "Jumlah Tidak Hadir harus berupa angka");
            txtTidak.requestFocus();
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
        javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) tblAbsen.getModel();
        int k = model.findColumn(kolom);
        if (k == -1) {
            return "";
        }
        Object isi = model.getValueAt(tblAbsen.convertRowIndexToModel(baris), k);
        return isi == null ? "" : isi.toString();
    }

    // isi kolom Nama Siswa otomatis dari ID Siswa
    private void isiNamaSiswa() {
        String id = txtIdSiswa.getText().trim();
        if (id.matches("\\d{1,9}")) {
            String nama = crud.namaSiswa(Integer.parseInt(id));
            txtNama.setText(nama == null ? "" : nama);
        } else {
            txtNama.setText("");
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabelJudul = new javax.swing.JLabel();
        jLabelInfo = new javax.swing.JLabel();
        btnKembali = new javax.swing.JButton();
        lblId = new javax.swing.JLabel();
        txtId = new javax.swing.JTextField();
        lblIdSiswa = new javax.swing.JLabel();
        txtIdSiswa = new javax.swing.JTextField();
        lblNama = new javax.swing.JLabel();
        txtNama = new javax.swing.JTextField();
        lblHadir = new javax.swing.JLabel();
        txtHadir = new javax.swing.JTextField();
        lblTidak = new javax.swing.JLabel();
        txtTidak = new javax.swing.JTextField();
        lblKet = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtKet = new javax.swing.JTextArea();
        btnSimpan = new javax.swing.JButton();
        btnUbah = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        btnBersih = new javax.swing.JButton();
        lblStatus = new javax.swing.JLabel();
        lblCari = new javax.swing.JLabel();
        txtCari = new javax.swing.JTextField();
        btnCari = new javax.swing.JButton();
        btnRefresh = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblAbsen = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setTitle("Data Absensi - Sistem Informasi Akademik TK Nurus Sholihah");

        jLabelJudul.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabelJudul.setText("Data Absensi");

        jLabelInfo.setText("Isi form lalu tekan Simpan untuk data baru. Klik baris tabel untuk mengubah atau menghapus.");

        btnKembali.setText("Kembali");
        btnKembali.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKembaliActionPerformed(evt);
            }
        });

        lblId.setText("ID");

        txtId.setEditable(false);

        lblIdSiswa.setText("ID Siswa");

        txtIdSiswa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtIdSiswaActionPerformed(evt);
            }
        });
        txtIdSiswa.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtIdSiswaFocusLost(evt);
            }
        });

        lblNama.setText("Nama Siswa");

        txtNama.setEditable(false);

        lblHadir.setText("Jumlah Hadir");


        lblTidak.setText("Jumlah Tidak Hadir");


        lblKet.setText("Keterangan Tidak Hadir");

        txtKet.setColumns(20);
        txtKet.setLineWrap(true);
        txtKet.setRows(3);
        txtKet.setWrapStyleWord(true);
        jScrollPane1.setViewportView(txtKet);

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

        tblAbsen.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblAbsenMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tblAbsen);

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
                            .addComponent(lblIdSiswa)
                            .addComponent(lblNama)
                            .addComponent(lblHadir)
                            .addComponent(lblTidak)
                            .addComponent(lblKet))
                        .addGap(12, 12, 12)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtIdSiswa, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtNama, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtHadir, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtTidak, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)))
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
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 860, Short.MAX_VALUE))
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
                    .addComponent(lblIdSiswa)
                    .addComponent(txtIdSiswa))
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNama)
                    .addComponent(txtNama))
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblHadir)
                    .addComponent(txtHadir))
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTidak)
                    .addComponent(txtTidak))
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblKet)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE))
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
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
                .addGap(24, 24, 24))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnKembaliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKembaliActionPerformed
        kembali();
    }//GEN-LAST:event_btnKembaliActionPerformed

    private void txtIdSiswaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIdSiswaActionPerformed
        isiNamaSiswa();
    }//GEN-LAST:event_txtIdSiswaActionPerformed

    private void txtIdSiswaFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtIdSiswaFocusLost
        isiNamaSiswa();
    }//GEN-LAST:event_txtIdSiswaFocusLost

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
        if (adaDipilih) {
            JOptionPane.showMessageDialog(this, "Data ini sudah ada di tabel. Tekan Bersih dulu untuk menambah data baru, atau Ubah untuk mengubahnya");
            return;
        }
        if (isianKosong()) {
            return;
        }
        String nama = txtNama.getText().trim();
        if (crud.simpanAbsen(Integer.parseInt(txtIdSiswa.getText().trim()), Integer.parseInt(txtHadir.getText().trim()), Integer.parseInt(txtTidak.getText().trim()), txtKet.getText().trim())) {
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
        if (crud.ubahAbsen(Integer.parseInt(txtId.getText().trim()), Integer.parseInt(txtIdSiswa.getText().trim()), Integer.parseInt(txtHadir.getText().trim()), Integer.parseInt(txtTidak.getText().trim()), txtKet.getText().trim())) {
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
                "Yakin hapus \"" + nama + "\"?",
                "Konfirmasi hapus", JOptionPane.YES_NO_OPTION);
        if (jawab == JOptionPane.YES_OPTION) {
            if (crud.hapusAbsen(Integer.parseInt(txtId.getText().trim()))) {
                tampilData();
                bersihForm();
                tampilStatus("Data \"" + nama + "\" dihapus");
            }
        }
    }//GEN-LAST:event_btnHapusActionPerformed

    private void btnBersihActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBersihActionPerformed
        bersihForm();
        txtIdSiswa.requestFocus();
    }//GEN-LAST:event_btnBersihActionPerformed

    private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariActionPerformed
        String kata = txtCari.getText().trim();
        DefaultTableModel hasil = crud.cariAbsen(kata);
        TabelUtil.tampil(tblAbsen, hasil, 0.5, 0.8, 2, 1, 1.2, 3);
        if (hasil.getRowCount() == 0 && !kata.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Data \"" + kata + "\" tidak ditemukan");
        }
    }//GEN-LAST:event_btnCariActionPerformed

    private void btnRefreshActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefreshActionPerformed
        txtCari.setText("");
        tampilData();
        bersihForm();
    }//GEN-LAST:event_btnRefreshActionPerformed

    private void tblAbsenMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblAbsenMouseClicked
        int baris = tblAbsen.getSelectedRow();
        if (baris == -1) {
            return;
        }
        txtId.setText(ambil(baris, "ID"));
        txtIdSiswa.setText(ambil(baris, "ID Siswa"));
        txtNama.setText(ambil(baris, "Nama Siswa"));
        txtHadir.setText(ambil(baris, "Jumlah Hadir"));
        txtTidak.setText(ambil(baris, "Jumlah Tidak Hadir"));
        txtKet.setText(ambil(baris, "Keterangan Tidak Hadir"));
        txtKet.setCaretPosition(0);
        adaDipilih = true;
    }//GEN-LAST:event_tblAbsenMouseClicked

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBersih;
    private javax.swing.JButton btnCari;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnKembali;
    private javax.swing.JButton btnRefresh;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JButton btnUbah;
    private javax.swing.JLabel jLabelInfo;
    private javax.swing.JLabel jLabelJudul;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblCari;
    private javax.swing.JLabel lblHadir;
    private javax.swing.JLabel lblId;
    private javax.swing.JLabel lblIdSiswa;
    private javax.swing.JLabel lblKet;
    private javax.swing.JLabel lblNama;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JLabel lblTidak;
    private javax.swing.JTable tblAbsen;
    private javax.swing.JTextField txtCari;
    private javax.swing.JTextField txtHadir;
    private javax.swing.JTextField txtId;
    private javax.swing.JTextField txtIdSiswa;
    private javax.swing.JTextArea txtKet;
    private javax.swing.JTextField txtNama;
    private javax.swing.JTextField txtTidak;
    // End of variables declaration//GEN-END:variables
}
