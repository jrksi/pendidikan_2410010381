package frame;

import crud.logicCrud;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 * Frame untuk mengelola Data Nilai: tambah, ubah, hapus, dan cari.
 * Klik satu baris di tabel, maka semua isiannya muncul di kolom isian
 * sehingga bisa langsung diubah (tombol Ubah) atau dihapus (tombol Hapus).
 * Tombol Kembali (atau tombol X) menutup frame ini dan menampilkan
 * Menu Utama lagi tanpa perlu run ulang.
 */
public class DataNilai extends javax.swing.JFrame {

    private final MenuUtama menu;
    private final logicCrud crud;
    private javax.swing.Timer timerStatus;

    // true kalau ada baris tabel yang sedang dipilih (isiannya sedang ditampilkan di form)
    private boolean adaDipilih = false;

    public DataNilai(MenuUtama menu, logicCrud crud) {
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
        TabelUtil.tampil(tblNilai, crud.tampilNilai(), 0.5, 0.8, 2, 1, 1, 1, 1, 0.8, 1.8);
    }

    private void bersihForm() {
        txtId.setText("");
        txtIdSiswa.setText("");
        txtNama.setText("");
        txtKehadiran.setText("");
        txtKeterampilan.setText("");
        txtKerohanian.setText("");
        txtAkumulasi.setText("");
        txtHuruf.setText("");
        txtKetNilai.setText("");
        adaDipilih = false;
        tblNilai.clearSelection();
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
        if (txtKehadiran.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nilai Kehadiran wajib diisi");
            txtKehadiran.requestFocus();
            return true;
        }
        if (txtKeterampilan.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nilai Keterampilan wajib diisi");
            txtKeterampilan.requestFocus();
            return true;
        }
        if (txtKerohanian.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nilai Kerohanian wajib diisi");
            txtKerohanian.requestFocus();
            return true;
        }
        if (!hitungNilai()) {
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
        javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) tblNilai.getModel();
        int k = model.findColumn(kolom);
        if (k == -1) {
            return "";
        }
        Object isi = model.getValueAt(tblNilai.convertRowIndexToModel(baris), k);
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

    // Hitung akumulasi (rata-rata tiga nilai), nilai huruf, dan keterangan.
    // true kalau ketiga nilai valid (angka 0 sampai 100).
    private boolean hitungNilai() {
        javax.swing.JTextField[] kolom = {txtKehadiran, txtKeterampilan, txtKerohanian};
        String[] nama = {"Nilai Kehadiran", "Nilai Keterampilan", "Nilai Kerohanian"};
        double total = 0;
        for (int i = 0; i < kolom.length; i++) {
            String s = kolom[i].getText().trim();
            if (!s.matches("\\d{1,3}(\\.\\d{1,2})?") || Double.parseDouble(s) > 100) {
                JOptionPane.showMessageDialog(this, nama[i] + " harus berupa angka 0 sampai 100");
                kolom[i].requestFocus();
                return false;
            }
            total += Double.parseDouble(s);
        }
        double rata = Math.round(total / 3 * 100) / 100.0;
        String huruf;
        String ket;
        if (rata >= 85) {
            huruf = "A";
            ket = "Sangat Baik";
        } else if (rata >= 70) {
            huruf = "B";
            ket = "Baik";
        } else if (rata >= 55) {
            huruf = "C";
            ket = "Cukup";
        } else {
            huruf = "D";
            ket = "Perlu Bimbingan";
        }
        txtAkumulasi.setText(String.format(java.util.Locale.US, "%.2f", rata));
        txtHuruf.setText(huruf);
        txtKetNilai.setText(ket);
        return true;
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
        lblKehadiran = new javax.swing.JLabel();
        txtKehadiran = new javax.swing.JTextField();
        lblKeterampilan = new javax.swing.JLabel();
        txtKeterampilan = new javax.swing.JTextField();
        lblKerohanian = new javax.swing.JLabel();
        txtKerohanian = new javax.swing.JTextField();
        btnHitung = new javax.swing.JButton();
        lblAkumulasi = new javax.swing.JLabel();
        txtAkumulasi = new javax.swing.JTextField();
        lblHuruf = new javax.swing.JLabel();
        txtHuruf = new javax.swing.JTextField();
        lblKetNilai = new javax.swing.JLabel();
        txtKetNilai = new javax.swing.JTextField();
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
        tblNilai = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setTitle("Data Nilai - Sistem Informasi Akademik TK Nurus Sholihah");

        jLabelJudul.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabelJudul.setText("Data Nilai");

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

        lblKehadiran.setText("Nilai Kehadiran");


        lblKeterampilan.setText("Nilai Keterampilan");


        lblKerohanian.setText("Nilai Kerohanian");


        btnHitung.setText("Hitung");
        btnHitung.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHitungActionPerformed(evt);
            }
        });

        lblAkumulasi.setText("Akumulasi Nilai");

        txtAkumulasi.setEditable(false);

        lblHuruf.setText("Nilai Huruf");

        txtHuruf.setEditable(false);

        lblKetNilai.setText("Keterangan Nilai");

        txtKetNilai.setEditable(false);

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

        tblNilai.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblNilaiMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblNilai);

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
                            .addComponent(lblKehadiran)
                            .addComponent(lblKeterampilan)
                            .addComponent(lblKerohanian)
                            .addComponent(lblAkumulasi)
                            .addComponent(lblHuruf)
                            .addComponent(lblKetNilai))
                        .addGap(12, 12, 12)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtIdSiswa, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtNama, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtKehadiran, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtKeterampilan, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtKerohanian, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnHitung)
                            .addComponent(txtAkumulasi, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtHuruf, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtKetNilai, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)))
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
                    .addComponent(lblIdSiswa)
                    .addComponent(txtIdSiswa))
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNama)
                    .addComponent(txtNama))
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblKehadiran)
                    .addComponent(txtKehadiran))
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblKeterampilan)
                    .addComponent(txtKeterampilan))
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblKerohanian)
                    .addComponent(txtKerohanian))
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnHitung))
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblAkumulasi)
                    .addComponent(txtAkumulasi))
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblHuruf)
                    .addComponent(txtHuruf))
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblKetNilai)
                    .addComponent(txtKetNilai))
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

    private void txtIdSiswaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIdSiswaActionPerformed
        isiNamaSiswa();
    }//GEN-LAST:event_txtIdSiswaActionPerformed

    private void txtIdSiswaFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtIdSiswaFocusLost
        isiNamaSiswa();
    }//GEN-LAST:event_txtIdSiswaFocusLost

    private void btnHitungActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHitungActionPerformed
        hitungNilai();
    }//GEN-LAST:event_btnHitungActionPerformed

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
        if (adaDipilih) {
            JOptionPane.showMessageDialog(this, "Data ini sudah ada di tabel. Tekan Bersih dulu untuk menambah data baru, atau Ubah untuk mengubahnya");
            return;
        }
        if (isianKosong()) {
            return;
        }
        String nama = txtNama.getText().trim();
        if (crud.simpanNilai(Integer.parseInt(txtIdSiswa.getText().trim()), txtKehadiran.getText().trim(), txtKeterampilan.getText().trim(), txtKerohanian.getText().trim(), txtAkumulasi.getText().trim(), txtHuruf.getText().trim(), txtKetNilai.getText().trim())) {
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
        if (crud.ubahNilai(Integer.parseInt(txtId.getText().trim()), Integer.parseInt(txtIdSiswa.getText().trim()), txtKehadiran.getText().trim(), txtKeterampilan.getText().trim(), txtKerohanian.getText().trim(), txtAkumulasi.getText().trim(), txtHuruf.getText().trim(), txtKetNilai.getText().trim())) {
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
            if (crud.hapusNilai(Integer.parseInt(txtId.getText().trim()))) {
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
        DefaultTableModel hasil = crud.cariNilai(kata);
        TabelUtil.tampil(tblNilai, hasil, 0.5, 0.8, 2, 1, 1, 1, 1, 0.8, 1.8);
        if (hasil.getRowCount() == 0 && !kata.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Data \"" + kata + "\" tidak ditemukan");
        }
    }//GEN-LAST:event_btnCariActionPerformed

    private void btnRefreshActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefreshActionPerformed
        txtCari.setText("");
        tampilData();
        bersihForm();
    }//GEN-LAST:event_btnRefreshActionPerformed

    private void tblNilaiMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblNilaiMouseClicked
        int baris = tblNilai.getSelectedRow();
        if (baris == -1) {
            return;
        }
        txtId.setText(ambil(baris, "ID"));
        txtIdSiswa.setText(ambil(baris, "ID Siswa"));
        txtNama.setText(ambil(baris, "Nama Siswa"));
        txtKehadiran.setText(ambil(baris, "Nilai Kehadiran"));
        txtKeterampilan.setText(ambil(baris, "Nilai Keterampilan"));
        txtKerohanian.setText(ambil(baris, "Nilai Kerohanian"));
        txtAkumulasi.setText(ambil(baris, "Akumulasi Nilai"));
        txtHuruf.setText(ambil(baris, "Nilai Huruf"));
        txtKetNilai.setText(ambil(baris, "Keterangan Nilai"));
        adaDipilih = true;
    }//GEN-LAST:event_tblNilaiMouseClicked

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBersih;
    private javax.swing.JButton btnCari;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnHitung;
    private javax.swing.JButton btnKembali;
    private javax.swing.JButton btnRefresh;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JButton btnUbah;
    private javax.swing.JLabel jLabelInfo;
    private javax.swing.JLabel jLabelJudul;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblAkumulasi;
    private javax.swing.JLabel lblCari;
    private javax.swing.JLabel lblHuruf;
    private javax.swing.JLabel lblId;
    private javax.swing.JLabel lblIdSiswa;
    private javax.swing.JLabel lblKehadiran;
    private javax.swing.JLabel lblKerohanian;
    private javax.swing.JLabel lblKetNilai;
    private javax.swing.JLabel lblKeterampilan;
    private javax.swing.JLabel lblNama;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JTable tblNilai;
    private javax.swing.JTextField txtAkumulasi;
    private javax.swing.JTextField txtCari;
    private javax.swing.JTextField txtHuruf;
    private javax.swing.JTextField txtId;
    private javax.swing.JTextField txtIdSiswa;
    private javax.swing.JTextField txtKehadiran;
    private javax.swing.JTextField txtKerohanian;
    private javax.swing.JTextField txtKetNilai;
    private javax.swing.JTextField txtKeterampilan;
    private javax.swing.JTextField txtNama;
    // End of variables declaration//GEN-END:variables
}
