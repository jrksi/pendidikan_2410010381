package frame;

import crud.logicCrud;
import javax.swing.JOptionPane;

/**
 * Laporan data TK Nurus Sholihah. Pilih jenis laporan, tekan Tampilkan,
 * lalu Cetak untuk mencetak (atau menyimpan sebagai PDF lewat printer PDF).
 * Tombol Kembali (atau tombol X) menampilkan Menu Utama lagi.
 */
public class Laporan extends javax.swing.JFrame {

    private final MenuUtama menu;
    private final logicCrud crud;

    public Laporan(MenuUtama menu, logicCrud crud) {
        this.menu = menu;
        this.crud = crud;
        initComponents();

        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                kembali();
            }
        });

        setSize(1000, 650);
        setLocationRelativeTo(menu);
        tampilLaporan();
    }

    private void kembali() {
        menu.setVisible(true);
        menu.toFront();
        dispose();
    }

    // Tampilkan data sesuai jenis laporan yang dipilih.
    private void tampilLaporan() {
        String jenis = (String) cmbJenis.getSelectedItem();
        if ("Data Guru".equals(jenis)) {
            TabelUtil.tampil(tblLaporan, crud.tampilGuru(), 0.5, 2, 1.2, 2, 2.5, 1.5);
        } else if ("Data Absensi".equals(jenis)) {
            TabelUtil.tampil(tblLaporan, crud.tampilAbsen(), 0.5, 0.8, 2, 1, 1.2, 3);
        } else if ("Data Nilai".equals(jenis)) {
            TabelUtil.tampil(tblLaporan, crud.tampilNilai(), 0.5, 0.8, 2, 1, 1, 1, 1, 0.8, 1.8);
        } else if ("Pembayaran SPP".equals(jenis)) {
            TabelUtil.tampil(tblLaporan, crud.tampilSpp(), 0.5, 1.2, 0.8, 2, 1.5);
        } else {
            TabelUtil.tampil(tblLaporan, crud.tampilSiswa(), 0.5, 2, 1.2, 2, 2, 2.5, 1.5);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblJudul = new javax.swing.JLabel();
        btnKembali = new javax.swing.JButton();
        lblJenis = new javax.swing.JLabel();
        cmbJenis = new javax.swing.JComboBox<>();
        btnTampil = new javax.swing.JButton();
        btnCetak = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblLaporan = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setTitle("Laporan - Sistem Informasi Akademik TK Nurus Sholihah");

        lblJudul.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblJudul.setText("Laporan");

        btnKembali.setText("Kembali");
        btnKembali.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKembaliActionPerformed(evt);
            }
        });

        lblJenis.setText("Jenis Laporan");

        cmbJenis.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Data Siswa", "Data Guru", "Data Absensi", "Data Nilai", "Pembayaran SPP" }));
        cmbJenis.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbJenisActionPerformed(evt);
            }
        });

        btnTampil.setText("Tampilkan");
        btnTampil.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTampilActionPerformed(evt);
            }
        });

        btnCetak.setText("Cetak");
        btnCetak.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCetakActionPerformed(evt);
            }
        });

        jScrollPane1.setViewportView(tblLaporan);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblJudul)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnKembali))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblJenis)
                        .addGap(12, 12, 12)
                        .addComponent(cmbJenis, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btnTampil)
                        .addGap(8, 8, 8)
                        .addComponent(btnCetak))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 860, Short.MAX_VALUE))
                .addGap(24, 24, 24))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblJudul)
                    .addComponent(btnKembali))
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblJenis)
                    .addComponent(cmbJenis)
                    .addComponent(btnTampil)
                    .addComponent(btnCetak))
                .addGap(16, 16, 16)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 400, Short.MAX_VALUE)
                .addGap(24, 24, 24))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnKembaliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKembaliActionPerformed
        kembali();
    }//GEN-LAST:event_btnKembaliActionPerformed

    private void cmbJenisActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbJenisActionPerformed
        tampilLaporan();
    }//GEN-LAST:event_cmbJenisActionPerformed

    private void btnTampilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTampilActionPerformed
        tampilLaporan();
    }//GEN-LAST:event_btnTampilActionPerformed

    private void btnCetakActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCetakActionPerformed
        tampilLaporan();
        if (tblLaporan.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "Tidak ada data untuk dicetak");
            return;
        }
        String jenis = (String) cmbJenis.getSelectedItem();
        try {
            java.text.MessageFormat judul = new java.text.MessageFormat("TK Nurus Sholihah - Laporan " + jenis);
            java.text.MessageFormat kaki = new java.text.MessageFormat("Halaman {0}");
            tblLaporan.print(javax.swing.JTable.PrintMode.FIT_WIDTH, judul, kaki);
        } catch (java.awt.print.PrinterException e) {
            JOptionPane.showMessageDialog(this, "Gagal mencetak: " + e.getMessage());
        }
    }//GEN-LAST:event_btnCetakActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCetak;
    private javax.swing.JButton btnKembali;
    private javax.swing.JButton btnTampil;
    private javax.swing.JComboBox<String> cmbJenis;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblJenis;
    private javax.swing.JLabel lblJudul;
    private javax.swing.JTable tblLaporan;
    // End of variables declaration//GEN-END:variables
}
