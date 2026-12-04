package frame;

import crud.logicCrud;
import javax.swing.JOptionPane;

/**
 * Menu Utama: pintu masuk ke Data Siswa, Data Guru, Data Absensi,
 * Data Nilai, Pembayaran SPP, dan Laporan. Satu koneksi database
 * dipakai bersama oleh semua frame.
 */
public class MenuUtama extends javax.swing.JFrame {

    private final logicCrud crud;

    public MenuUtama(logicCrud crud) {
        this.crud = crud;
        initComponents();
        setLocationRelativeTo(null);

        // koneksi database ditutup saat jendela utama ditutup
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                MenuUtama.this.crud.tutupKoneksi();
            }
        });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblJudul = new javax.swing.JLabel();
        btnSiswa = new javax.swing.JButton();
        btnGuru = new javax.swing.JButton();
        btnAbsensi = new javax.swing.JButton();
        btnNilai = new javax.swing.JButton();
        btnSpp = new javax.swing.JButton();
        btnLaporan = new javax.swing.JButton();
        btnLogout = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Menu Utama - Sistem Informasi Akademik TK Nurus Sholihah");

        lblJudul.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblJudul.setText("SISTEM INFORMASI AKADEMIK TK NURUS SHOLIHAH");

        btnSiswa.setText("DATA SISWA");
        btnSiswa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSiswaActionPerformed(evt);
            }
        });

        btnGuru.setText("DATA GURU");
        btnGuru.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuruActionPerformed(evt);
            }
        });

        btnAbsensi.setText("DATA ABSENSI");
        btnAbsensi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAbsensiActionPerformed(evt);
            }
        });

        btnNilai.setText("DATA NILAI");
        btnNilai.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNilaiActionPerformed(evt);
            }
        });

        btnSpp.setText("PEMBAYARAN SPP");
        btnSpp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSppActionPerformed(evt);
            }
        });

        btnLaporan.setText("LAPORAN");
        btnLaporan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLaporanActionPerformed(evt);
            }
        });

        btnLogout.setText("LOGOUT");
        btnLogout.setForeground(new java.awt.Color(200, 0, 0));
        btnLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLogoutActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                    .addComponent(lblJudul)
                    .addComponent(btnSiswa, javax.swing.GroupLayout.PREFERRED_SIZE, 280, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnGuru, javax.swing.GroupLayout.PREFERRED_SIZE, 280, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAbsensi, javax.swing.GroupLayout.PREFERRED_SIZE, 280, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnNilai, javax.swing.GroupLayout.PREFERRED_SIZE, 280, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSpp, javax.swing.GroupLayout.PREFERRED_SIZE, 280, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnLaporan, javax.swing.GroupLayout.PREFERRED_SIZE, 280, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnLogout, javax.swing.GroupLayout.PREFERRED_SIZE, 280, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(40, 40, 40))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(lblJudul)
                .addGap(24, 24, 24)
                .addComponent(btnSiswa)
                .addGap(10, 10, 10)
                .addComponent(btnGuru)
                .addGap(10, 10, 10)
                .addComponent(btnAbsensi)
                .addGap(10, 10, 10)
                .addComponent(btnNilai)
                .addGap(10, 10, 10)
                .addComponent(btnSpp)
                .addGap(10, 10, 10)
                .addComponent(btnLaporan)
                .addGap(10, 10, 10)
                .addComponent(btnLogout)
                .addGap(28, 28, 28))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnSiswaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSiswaActionPerformed
        // buka frame, Menu Utama disembunyikan dulu
        new DataSiswa(this, crud).setVisible(true);
        setVisible(false);
    }//GEN-LAST:event_btnSiswaActionPerformed

    private void btnGuruActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuruActionPerformed
        // buka frame, Menu Utama disembunyikan dulu
        new DataGuru(this, crud).setVisible(true);
        setVisible(false);
    }//GEN-LAST:event_btnGuruActionPerformed

    private void btnAbsensiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAbsensiActionPerformed
        // buka frame, Menu Utama disembunyikan dulu
        new DataAbsensi(this, crud).setVisible(true);
        setVisible(false);
    }//GEN-LAST:event_btnAbsensiActionPerformed

    private void btnNilaiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNilaiActionPerformed
        // buka frame, Menu Utama disembunyikan dulu
        new DataNilai(this, crud).setVisible(true);
        setVisible(false);
    }//GEN-LAST:event_btnNilaiActionPerformed

    private void btnSppActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSppActionPerformed
        // buka frame, Menu Utama disembunyikan dulu
        new PembayaranSPP(this, crud).setVisible(true);
        setVisible(false);
    }//GEN-LAST:event_btnSppActionPerformed

    private void btnLaporanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLaporanActionPerformed
        // buka frame, Menu Utama disembunyikan dulu
        new Laporan(this, crud).setVisible(true);
        setVisible(false);
    }//GEN-LAST:event_btnLaporanActionPerformed

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
        int jawab = JOptionPane.showConfirmDialog(this, "Yakin ingin logout?",
                "Konfirmasi logout", JOptionPane.YES_NO_OPTION);
        if (jawab == JOptionPane.YES_OPTION) {
            new Login(crud).setVisible(true);
            dispose();
        }
    }//GEN-LAST:event_btnLogoutActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAbsensi;
    private javax.swing.JButton btnGuru;
    private javax.swing.JButton btnLaporan;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnNilai;
    private javax.swing.JButton btnSiswa;
    private javax.swing.JButton btnSpp;
    private javax.swing.JLabel lblJudul;
    // End of variables declaration//GEN-END:variables
}
