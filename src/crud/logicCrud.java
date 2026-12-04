package crud;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class logicCrud {

    private Connection koneksi;
    private String user = "root";
    private String pass = "";
    private String Urldb = "jdbc:mysql://localhost/db_akademik_tk";

// =========================== KONEKSI ==============================
// ==================================================================

    public logicCrud() {
        bukaKoneksi();
    }

    public logicCrud(String Urldb, String user, String pass) {
        this.Urldb = Urldb;
        this.user = user;
        this.pass = pass;
        bukaKoneksi();
    }

    private void bukaKoneksi() {
        try {
            // Driver baru (Connector/J 8 ke atas) dicoba dulu, kalau tidak ada
            // dipakai driver lama (Connector/J 5.x), seperti pola sebelumnya.
            Driver driverku;
            try {
                driverku = (Driver) Class.forName("com.mysql.cj.jdbc.Driver").getDeclaredConstructor().newInstance();
            } catch (ClassNotFoundException e) {
                driverku = (Driver) Class.forName("com.mysql.jdbc.Driver").getDeclaredConstructor().newInstance();
            }
            DriverManager.registerDriver(driverku);
            this.koneksi = DriverManager.getConnection(Urldb, user, pass);
            System.out.println("Berhasil dikoneksikan...");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.out.println("gagal dikoneksikan pastikan nama database (db_akademik_tk)");
        }
    }

    public Connection getKoneksi() {
        return this.koneksi;
    }

    public void tutupKoneksi() {
        try {
            if (this.koneksi != null) {
                this.koneksi.close();
                System.out.println("Koneksi ditutup");
            }
        } catch (SQLException e) {
            System.err.println(e.toString());
        }
    }

// ========================= DUPLICATE KEY ==========================
// ==================================================================
// Mengembalikan true kalau nilai sudah ada di kolom tersebut.
// Dipakai untuk cek data ganda (username login) dan contoh data di main.

    public boolean duplicateKey(String tabel, String kolom, String nilai) {
        boolean hasil = false;
        try {
            String sqlcek = "select * from " + tabel + " where " + kolom + "=?";
            PreparedStatement cek = this.koneksi.prepareStatement(sqlcek);
            cek.setString(1, nilai);
            ResultSet rs = cek.executeQuery();

            hasil = rs.next();

            rs.close();
            cek.close();
        } catch (Exception e) {
            System.err.println(e.toString());
        }
        return hasil;
    }

// ============================ NAMA SISWA ==========================
// ==================================================================
// Absensi, nilai, dan pembayaran SPP menyimpan nama siswa. Nama diambil
// dari tbsiswa berdasarkan ID_siswa supaya selalu sama dengan data siswa.
// Mengembalikan null kalau ID_siswa tidak ada.

    public String namaSiswa(int idSiswa) {
        String nama = null;
        try {
            String sqlnama = "select nama from tbsiswa where ID_siswa=?";
            PreparedStatement cek = this.koneksi.prepareStatement(sqlnama);
            cek.setInt(1, idSiswa);
            ResultSet rs = cek.executeQuery();
            if (rs.next()) {
                nama = rs.getString("nama");
            }
            rs.close();
            cek.close();
        } catch (Exception e) {
            System.err.println(e.toString());
        }
        return nama;
    }

// ============================== LOGIN =============================
// ==================================================================
// Password boleh tersimpan apa adanya atau sebagai hash SHA-256
// (kolom password varchar(64)). Keduanya diterima.

    private String sha256(String teks) {
        try {
            java.security.MessageDigest md = java.security.MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(teks.getBytes(java.nio.charset.StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : hash) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (Exception e) {
            return teks;
        }
    }

    public boolean login(String username, String password) {
        boolean hasil = false;
        try {
            String sqllogin = "select * from tblogin where username=? and (password=? or password=?)";
            PreparedStatement cek = this.koneksi.prepareStatement(sqllogin);
            cek.setString(1, username);
            cek.setString(2, password);
            cek.setString(3, sha256(password));
            ResultSet rs = cek.executeQuery();

            hasil = rs.next();

            rs.close();
            cek.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return hasil;
    }

    public boolean simpanLogin(String username, String password) {
        try {
            if (duplicateKey("tblogin", "username", username)) {
                JOptionPane.showMessageDialog(null, "Username sudah terdaftar");
                return false;
            }
            String sqlsimpan = "insert into tblogin (username,password)" +
                    "value(?,?)";
            PreparedStatement simpan = this.koneksi.prepareStatement(sqlsimpan);
            simpan.setString(1, username);
            simpan.setString(2, sha256(password));

            simpan.executeUpdate();
            simpan.close();
            return true;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
    }

// ============= CREATE =============================================
// ==================================================================

// ------------------------------ SISWA -----------------------------

    public boolean simpanSiswa(String pNama, String pJk, String pTtl, String pOrtu, String pAlamat, String pTelp) {
        try {
            String sqlsimpan = "insert into tbsiswa (nama,jenis_kelamin,ttl,nama_ortu,alamat,no_telp)" +
                    "value(?,?,?,?,?,?)";
            PreparedStatement simpan = this.koneksi.prepareStatement(sqlsimpan);
            simpan.setString(1, pNama);
            simpan.setString(2, pJk);
            simpan.setString(3, pTtl);
            simpan.setString(4, pOrtu);
            simpan.setString(5, pAlamat);
            simpan.setString(6, pTelp);

            simpan.executeUpdate();
            simpan.close();
            return true;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
    }

// ------------------------------ GURU -----------------------------

    public boolean simpanGuru(String pNama, String pJk, String pTtl, String pAlamat, String pTelp) {
        try {
            String sqlsimpan = "insert into tbguru (nama,jk,ttl,alamat,no_telp)" +
                    "value(?,?,?,?,?)";
            PreparedStatement simpan = this.koneksi.prepareStatement(sqlsimpan);
            simpan.setString(1, pNama);
            simpan.setString(2, pJk);
            simpan.setString(3, pTtl);
            simpan.setString(4, pAlamat);
            simpan.setString(5, pTelp);

            simpan.executeUpdate();
            simpan.close();
            return true;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
    }

// ------------------------------ ABSEN -----------------------------

    public boolean simpanAbsen(int pIdSiswa, int pHadir, int pTidak, String pKet) {
        try {
            String nama = namaSiswa(pIdSiswa);
            if (nama == null) {
                JOptionPane.showMessageDialog(null, "ID Siswa belum ada, simpan dulu di data Siswa");
                return false;
            }
            String sqlsimpan = "insert into tbabsen (ID_siswa,nama,jumlah_hadir,jumlah_tidakhadir,keterangan_tidakhadir)" +
                    "value(?,?,?,?,?)";
            PreparedStatement simpan = this.koneksi.prepareStatement(sqlsimpan);
            simpan.setInt(1, pIdSiswa);
            simpan.setString(2, nama);
            simpan.setInt(3, pHadir);
            simpan.setInt(4, pTidak);
            simpan.setString(5, pKet);

            simpan.executeUpdate();
            simpan.close();
            return true;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
    }

// ------------------------------ NILAI -----------------------------

    public boolean simpanNilai(int pIdSiswa, String pKehadiran, String pKeterampilan, String pKerohanian, String pAkumulasi, String pHuruf, String pKetNilai) {
        try {
            String nama = namaSiswa(pIdSiswa);
            if (nama == null) {
                JOptionPane.showMessageDialog(null, "ID Siswa belum ada, simpan dulu di data Siswa");
                return false;
            }
            String sqlsimpan = "insert into tbnilai (ID_siswa,nama,nilai_kehadiran,nilai_keterampilan,nilai_kerohanian,akumulasi,nilai_huruf,ket_nilai)" +
                    "value(?,?,?,?,?,?,?,?)";
            PreparedStatement simpan = this.koneksi.prepareStatement(sqlsimpan);
            simpan.setInt(1, pIdSiswa);
            simpan.setString(2, nama);
            simpan.setBigDecimal(3, new java.math.BigDecimal(pKehadiran));
            simpan.setBigDecimal(4, new java.math.BigDecimal(pKeterampilan));
            simpan.setBigDecimal(5, new java.math.BigDecimal(pKerohanian));
            simpan.setBigDecimal(6, new java.math.BigDecimal(pAkumulasi));
            simpan.setString(7, pHuruf);
            simpan.setString(8, pKetNilai);

            simpan.executeUpdate();
            simpan.close();
            return true;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
    }

// ------------------------------ SPP -----------------------------

    public boolean simpanSpp(String pTanggal, int pIdSiswa, String pTotal) {
        try {
            String nama = namaSiswa(pIdSiswa);
            if (nama == null) {
                JOptionPane.showMessageDialog(null, "ID Siswa belum ada, simpan dulu di data Siswa");
                return false;
            }
            String sqlsimpan = "insert into tbbayar_spp (tgl,ID_siswa,nama,total_bayar)" +
                    "value(?,?,?,?)";
            PreparedStatement simpan = this.koneksi.prepareStatement(sqlsimpan);
            simpan.setDate(1, java.sql.Date.valueOf(pTanggal));
            simpan.setInt(2, pIdSiswa);
            simpan.setString(3, nama);
            simpan.setBigDecimal(4, new java.math.BigDecimal(pTotal));

            simpan.executeUpdate();
            simpan.close();
            return true;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
    }

// ============= READ ===============================================
// ==================================================================
// Setiap method mengembalikan DefaultTableModel yang siap dipasang
// ke JTable:  tabel.setModel(crud.tampilSiswa());

// ------------------------------ SISWA -----------------------------

    public DefaultTableModel tampilSiswa() {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Nama Lengkap");
        model.addColumn("Jenis Kelamin");
        model.addColumn("Tempat Tanggal Lahir");
        model.addColumn("Nama Orang Tua / Wali");
        model.addColumn("Alamat");
        model.addColumn("No. Telepon");
        try {
            String sqltampil = "select * from tbsiswa order by ID_siswa";
            PreparedStatement tampil = this.koneksi.prepareStatement(sqltampil);
            ResultSet hasil = tampil.executeQuery();

            while (hasil.next()) {
                model.addRow(new Object[]{
                    hasil.getInt("ID_siswa"),
                    hasil.getString("nama"),
                    hasil.getString("jenis_kelamin"),
                    hasil.getString("ttl"),
                    hasil.getString("nama_ortu"),
                    hasil.getString("alamat"),
                    hasil.getString("no_telp")
                });
            }
            hasil.close();
            tampil.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return model;
    }

// ------------------------------ GURU -----------------------------

    public DefaultTableModel tampilGuru() {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Nama Lengkap");
        model.addColumn("Jenis Kelamin");
        model.addColumn("Tempat Tanggal Lahir");
        model.addColumn("Alamat");
        model.addColumn("No. Telepon");
        try {
            String sqltampil = "select * from tbguru order by ID_guru";
            PreparedStatement tampil = this.koneksi.prepareStatement(sqltampil);
            ResultSet hasil = tampil.executeQuery();

            while (hasil.next()) {
                model.addRow(new Object[]{
                    hasil.getInt("ID_guru"),
                    hasil.getString("nama"),
                    hasil.getString("jk"),
                    hasil.getString("ttl"),
                    hasil.getString("alamat"),
                    hasil.getString("no_telp")
                });
            }
            hasil.close();
            tampil.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return model;
    }

// ------------------------------ ABSEN -----------------------------

    public DefaultTableModel tampilAbsen() {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("ID Siswa");
        model.addColumn("Nama Siswa");
        model.addColumn("Jumlah Hadir");
        model.addColumn("Jumlah Tidak Hadir");
        model.addColumn("Keterangan Tidak Hadir");
        try {
            String sqltampil = "select * from tbabsen order by ID_Absen";
            PreparedStatement tampil = this.koneksi.prepareStatement(sqltampil);
            ResultSet hasil = tampil.executeQuery();

            while (hasil.next()) {
                model.addRow(new Object[]{
                    hasil.getInt("ID_Absen"),
                    hasil.getInt("ID_siswa"),
                    hasil.getString("nama"),
                    hasil.getInt("jumlah_hadir"),
                    hasil.getInt("jumlah_tidakhadir"),
                    hasil.getString("keterangan_tidakhadir")
                });
            }
            hasil.close();
            tampil.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return model;
    }

// ------------------------------ NILAI -----------------------------

    public DefaultTableModel tampilNilai() {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("ID Siswa");
        model.addColumn("Nama Siswa");
        model.addColumn("Nilai Kehadiran");
        model.addColumn("Nilai Keterampilan");
        model.addColumn("Nilai Kerohanian");
        model.addColumn("Akumulasi Nilai");
        model.addColumn("Nilai Huruf");
        model.addColumn("Keterangan Nilai");
        try {
            String sqltampil = "select * from tbnilai order by ID_Nilai";
            PreparedStatement tampil = this.koneksi.prepareStatement(sqltampil);
            ResultSet hasil = tampil.executeQuery();

            while (hasil.next()) {
                model.addRow(new Object[]{
                    hasil.getInt("ID_Nilai"),
                    hasil.getInt("ID_siswa"),
                    hasil.getString("nama"),
                    hasil.getString("nilai_kehadiran"),
                    hasil.getString("nilai_keterampilan"),
                    hasil.getString("nilai_kerohanian"),
                    hasil.getString("akumulasi"),
                    hasil.getString("nilai_huruf"),
                    hasil.getString("ket_nilai")
                });
            }
            hasil.close();
            tampil.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return model;
    }

// ------------------------------ SPP -----------------------------

    public DefaultTableModel tampilSpp() {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Tanggal");
        model.addColumn("ID Siswa");
        model.addColumn("Nama Siswa");
        model.addColumn("Total Bayar");
        try {
            String sqltampil = "select * from tbbayar_spp order by ID_spp";
            PreparedStatement tampil = this.koneksi.prepareStatement(sqltampil);
            ResultSet hasil = tampil.executeQuery();

            while (hasil.next()) {
                model.addRow(new Object[]{
                    hasil.getInt("ID_spp"),
                    hasil.getString("tgl"),
                    hasil.getInt("ID_siswa"),
                    hasil.getString("nama"),
                    hasil.getString("total_bayar")
                });
            }
            hasil.close();
            tampil.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return model;
    }

// ============= SEARCH =============================================
// ==================================================================
// Mencari kata di semua kolom tabel memakai LIKE (dipakai tombol Cari).
// Kalau kata kosong, semua data ikut tampil.

// ------------------------------ SISWA -----------------------------

    public DefaultTableModel cariSiswa(String kata) {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Nama Lengkap");
        model.addColumn("Jenis Kelamin");
        model.addColumn("Tempat Tanggal Lahir");
        model.addColumn("Nama Orang Tua / Wali");
        model.addColumn("Alamat");
        model.addColumn("No. Telepon");
        try {
            String sqlcari = "select * from tbsiswa where cast(ID_siswa as char) like ? or cast(nama as char) like ? or cast(jenis_kelamin as char) like ? or cast(ttl as char) like ? or cast(nama_ortu as char) like ? or cast(alamat as char) like ? or cast(no_telp as char) like ? order by ID_siswa";
            PreparedStatement cari = this.koneksi.prepareStatement(sqlcari);
            String kunci = "%" + kata + "%";
            for (int i = 1; i <= 7; i++) {
                cari.setString(i, kunci);
            }
            ResultSet hasil = cari.executeQuery();

            while (hasil.next()) {
                model.addRow(new Object[]{
                    hasil.getInt("ID_siswa"),
                    hasil.getString("nama"),
                    hasil.getString("jenis_kelamin"),
                    hasil.getString("ttl"),
                    hasil.getString("nama_ortu"),
                    hasil.getString("alamat"),
                    hasil.getString("no_telp")
                });
            }
            hasil.close();
            cari.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return model;
    }

// ------------------------------ GURU -----------------------------

    public DefaultTableModel cariGuru(String kata) {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Nama Lengkap");
        model.addColumn("Jenis Kelamin");
        model.addColumn("Tempat Tanggal Lahir");
        model.addColumn("Alamat");
        model.addColumn("No. Telepon");
        try {
            String sqlcari = "select * from tbguru where cast(ID_guru as char) like ? or cast(nama as char) like ? or cast(jk as char) like ? or cast(ttl as char) like ? or cast(alamat as char) like ? or cast(no_telp as char) like ? order by ID_guru";
            PreparedStatement cari = this.koneksi.prepareStatement(sqlcari);
            String kunci = "%" + kata + "%";
            for (int i = 1; i <= 6; i++) {
                cari.setString(i, kunci);
            }
            ResultSet hasil = cari.executeQuery();

            while (hasil.next()) {
                model.addRow(new Object[]{
                    hasil.getInt("ID_guru"),
                    hasil.getString("nama"),
                    hasil.getString("jk"),
                    hasil.getString("ttl"),
                    hasil.getString("alamat"),
                    hasil.getString("no_telp")
                });
            }
            hasil.close();
            cari.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return model;
    }

// ------------------------------ ABSEN -----------------------------

    public DefaultTableModel cariAbsen(String kata) {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("ID Siswa");
        model.addColumn("Nama Siswa");
        model.addColumn("Jumlah Hadir");
        model.addColumn("Jumlah Tidak Hadir");
        model.addColumn("Keterangan Tidak Hadir");
        try {
            String sqlcari = "select * from tbabsen where cast(ID_Absen as char) like ? or cast(ID_siswa as char) like ? or cast(nama as char) like ? or cast(jumlah_hadir as char) like ? or cast(jumlah_tidakhadir as char) like ? or cast(keterangan_tidakhadir as char) like ? order by ID_Absen";
            PreparedStatement cari = this.koneksi.prepareStatement(sqlcari);
            String kunci = "%" + kata + "%";
            for (int i = 1; i <= 6; i++) {
                cari.setString(i, kunci);
            }
            ResultSet hasil = cari.executeQuery();

            while (hasil.next()) {
                model.addRow(new Object[]{
                    hasil.getInt("ID_Absen"),
                    hasil.getInt("ID_siswa"),
                    hasil.getString("nama"),
                    hasil.getInt("jumlah_hadir"),
                    hasil.getInt("jumlah_tidakhadir"),
                    hasil.getString("keterangan_tidakhadir")
                });
            }
            hasil.close();
            cari.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return model;
    }

// ------------------------------ NILAI -----------------------------

    public DefaultTableModel cariNilai(String kata) {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("ID Siswa");
        model.addColumn("Nama Siswa");
        model.addColumn("Nilai Kehadiran");
        model.addColumn("Nilai Keterampilan");
        model.addColumn("Nilai Kerohanian");
        model.addColumn("Akumulasi Nilai");
        model.addColumn("Nilai Huruf");
        model.addColumn("Keterangan Nilai");
        try {
            String sqlcari = "select * from tbnilai where cast(ID_Nilai as char) like ? or cast(ID_siswa as char) like ? or cast(nama as char) like ? or cast(nilai_kehadiran as char) like ? or cast(nilai_keterampilan as char) like ? or cast(nilai_kerohanian as char) like ? or cast(akumulasi as char) like ? or cast(nilai_huruf as char) like ? or cast(ket_nilai as char) like ? order by ID_Nilai";
            PreparedStatement cari = this.koneksi.prepareStatement(sqlcari);
            String kunci = "%" + kata + "%";
            for (int i = 1; i <= 9; i++) {
                cari.setString(i, kunci);
            }
            ResultSet hasil = cari.executeQuery();

            while (hasil.next()) {
                model.addRow(new Object[]{
                    hasil.getInt("ID_Nilai"),
                    hasil.getInt("ID_siswa"),
                    hasil.getString("nama"),
                    hasil.getString("nilai_kehadiran"),
                    hasil.getString("nilai_keterampilan"),
                    hasil.getString("nilai_kerohanian"),
                    hasil.getString("akumulasi"),
                    hasil.getString("nilai_huruf"),
                    hasil.getString("ket_nilai")
                });
            }
            hasil.close();
            cari.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return model;
    }

// ------------------------------ SPP -----------------------------

    public DefaultTableModel cariSpp(String kata) {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Tanggal");
        model.addColumn("ID Siswa");
        model.addColumn("Nama Siswa");
        model.addColumn("Total Bayar");
        try {
            String sqlcari = "select * from tbbayar_spp where cast(ID_spp as char) like ? or cast(tgl as char) like ? or cast(ID_siswa as char) like ? or cast(nama as char) like ? or cast(total_bayar as char) like ? order by ID_spp";
            PreparedStatement cari = this.koneksi.prepareStatement(sqlcari);
            String kunci = "%" + kata + "%";
            for (int i = 1; i <= 5; i++) {
                cari.setString(i, kunci);
            }
            ResultSet hasil = cari.executeQuery();

            while (hasil.next()) {
                model.addRow(new Object[]{
                    hasil.getInt("ID_spp"),
                    hasil.getString("tgl"),
                    hasil.getInt("ID_siswa"),
                    hasil.getString("nama"),
                    hasil.getString("total_bayar")
                });
            }
            hasil.close();
            cari.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return model;
    }

// ============= UPDATE =============================================
// ==================================================================

// ------------------------------ SISWA -----------------------------

    public boolean ubahSiswa(int id, String pNama, String pJk, String pTtl, String pOrtu, String pAlamat, String pTelp) {
        try {
            String sqlubah = "update tbsiswa set nama=?, jenis_kelamin=?, ttl=?, nama_ortu=?, alamat=?, no_telp=? where ID_siswa=?";
            PreparedStatement ubah = this.koneksi.prepareStatement(sqlubah);
            ubah.setString(1, pNama);
            ubah.setString(2, pJk);
            ubah.setString(3, pTtl);
            ubah.setString(4, pOrtu);
            ubah.setString(5, pAlamat);
            ubah.setString(6, pTelp);
            ubah.setInt(7, id);

            int jumlah = ubah.executeUpdate();
            ubah.close();
            if (jumlah > 0) {
                return true;
            }
            JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            return false;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
    }

// ------------------------------ GURU -----------------------------

    public boolean ubahGuru(int id, String pNama, String pJk, String pTtl, String pAlamat, String pTelp) {
        try {
            String sqlubah = "update tbguru set nama=?, jk=?, ttl=?, alamat=?, no_telp=? where ID_guru=?";
            PreparedStatement ubah = this.koneksi.prepareStatement(sqlubah);
            ubah.setString(1, pNama);
            ubah.setString(2, pJk);
            ubah.setString(3, pTtl);
            ubah.setString(4, pAlamat);
            ubah.setString(5, pTelp);
            ubah.setInt(6, id);

            int jumlah = ubah.executeUpdate();
            ubah.close();
            if (jumlah > 0) {
                return true;
            }
            JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            return false;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
    }

// ------------------------------ ABSEN -----------------------------

    public boolean ubahAbsen(int id, int pIdSiswa, int pHadir, int pTidak, String pKet) {
        try {
            String nama = namaSiswa(pIdSiswa);
            if (nama == null) {
                JOptionPane.showMessageDialog(null, "ID Siswa belum ada, simpan dulu di data Siswa");
                return false;
            }
            String sqlubah = "update tbabsen set ID_siswa=?, nama=?, jumlah_hadir=?, jumlah_tidakhadir=?, keterangan_tidakhadir=? where ID_Absen=?";
            PreparedStatement ubah = this.koneksi.prepareStatement(sqlubah);
            ubah.setInt(1, pIdSiswa);
            ubah.setString(2, nama);
            ubah.setInt(3, pHadir);
            ubah.setInt(4, pTidak);
            ubah.setString(5, pKet);
            ubah.setInt(6, id);

            int jumlah = ubah.executeUpdate();
            ubah.close();
            if (jumlah > 0) {
                return true;
            }
            JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            return false;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
    }

// ------------------------------ NILAI -----------------------------

    public boolean ubahNilai(int id, int pIdSiswa, String pKehadiran, String pKeterampilan, String pKerohanian, String pAkumulasi, String pHuruf, String pKetNilai) {
        try {
            String nama = namaSiswa(pIdSiswa);
            if (nama == null) {
                JOptionPane.showMessageDialog(null, "ID Siswa belum ada, simpan dulu di data Siswa");
                return false;
            }
            String sqlubah = "update tbnilai set ID_siswa=?, nama=?, nilai_kehadiran=?, nilai_keterampilan=?, nilai_kerohanian=?, akumulasi=?, nilai_huruf=?, ket_nilai=? where ID_Nilai=?";
            PreparedStatement ubah = this.koneksi.prepareStatement(sqlubah);
            ubah.setInt(1, pIdSiswa);
            ubah.setString(2, nama);
            ubah.setBigDecimal(3, new java.math.BigDecimal(pKehadiran));
            ubah.setBigDecimal(4, new java.math.BigDecimal(pKeterampilan));
            ubah.setBigDecimal(5, new java.math.BigDecimal(pKerohanian));
            ubah.setBigDecimal(6, new java.math.BigDecimal(pAkumulasi));
            ubah.setString(7, pHuruf);
            ubah.setString(8, pKetNilai);
            ubah.setInt(9, id);

            int jumlah = ubah.executeUpdate();
            ubah.close();
            if (jumlah > 0) {
                return true;
            }
            JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            return false;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
    }

// ------------------------------ SPP -----------------------------

    public boolean ubahSpp(int id, String pTanggal, int pIdSiswa, String pTotal) {
        try {
            String nama = namaSiswa(pIdSiswa);
            if (nama == null) {
                JOptionPane.showMessageDialog(null, "ID Siswa belum ada, simpan dulu di data Siswa");
                return false;
            }
            String sqlubah = "update tbbayar_spp set tgl=?, ID_siswa=?, nama=?, total_bayar=? where ID_spp=?";
            PreparedStatement ubah = this.koneksi.prepareStatement(sqlubah);
            ubah.setDate(1, java.sql.Date.valueOf(pTanggal));
            ubah.setInt(2, pIdSiswa);
            ubah.setString(3, nama);
            ubah.setBigDecimal(4, new java.math.BigDecimal(pTotal));
            ubah.setInt(5, id);

            int jumlah = ubah.executeUpdate();
            ubah.close();
            if (jumlah > 0) {
                return true;
            }
            JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            return false;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
    }

// ============= DELETE =============================================
// ==================================================================
// Hapus data siswa juga menghapus absensi, nilai, dan SPP milik siswa itu.

// ------------------------------ SISWA -----------------------------

    public boolean hapusSiswa(int id) {
        try {
            String sqlhapus_tbabsen = "delete from tbabsen where ID_siswa=?";
            PreparedStatement hapus_tbabsen = this.koneksi.prepareStatement(sqlhapus_tbabsen);
            hapus_tbabsen.setInt(1, id);
            hapus_tbabsen.executeUpdate();
            hapus_tbabsen.close();

            String sqlhapus_tbnilai = "delete from tbnilai where ID_siswa=?";
            PreparedStatement hapus_tbnilai = this.koneksi.prepareStatement(sqlhapus_tbnilai);
            hapus_tbnilai.setInt(1, id);
            hapus_tbnilai.executeUpdate();
            hapus_tbnilai.close();

            String sqlhapus_tbbayar_spp = "delete from tbbayar_spp where ID_siswa=?";
            PreparedStatement hapus_tbbayar_spp = this.koneksi.prepareStatement(sqlhapus_tbbayar_spp);
            hapus_tbbayar_spp.setInt(1, id);
            hapus_tbbayar_spp.executeUpdate();
            hapus_tbbayar_spp.close();

            String sqlhapus = "delete from tbsiswa where ID_siswa=?";
            PreparedStatement hapus = this.koneksi.prepareStatement(sqlhapus);
            hapus.setInt(1, id);

            int jumlah = hapus.executeUpdate();
            hapus.close();
            if (jumlah > 0) {
                return true;
            }
            JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            return false;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
    }

// ------------------------------ GURU -----------------------------

    public boolean hapusGuru(int id) {
        try {
            String sqlhapus = "delete from tbguru where ID_guru=?";
            PreparedStatement hapus = this.koneksi.prepareStatement(sqlhapus);
            hapus.setInt(1, id);

            int jumlah = hapus.executeUpdate();
            hapus.close();
            if (jumlah > 0) {
                return true;
            }
            JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            return false;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
    }

// ------------------------------ ABSEN -----------------------------

    public boolean hapusAbsen(int id) {
        try {
            String sqlhapus = "delete from tbabsen where ID_Absen=?";
            PreparedStatement hapus = this.koneksi.prepareStatement(sqlhapus);
            hapus.setInt(1, id);

            int jumlah = hapus.executeUpdate();
            hapus.close();
            if (jumlah > 0) {
                return true;
            }
            JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            return false;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
    }

// ------------------------------ NILAI -----------------------------

    public boolean hapusNilai(int id) {
        try {
            String sqlhapus = "delete from tbnilai where ID_Nilai=?";
            PreparedStatement hapus = this.koneksi.prepareStatement(sqlhapus);
            hapus.setInt(1, id);

            int jumlah = hapus.executeUpdate();
            hapus.close();
            if (jumlah > 0) {
                return true;
            }
            JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            return false;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
    }

// ------------------------------ SPP -----------------------------

    public boolean hapusSpp(int id) {
        try {
            String sqlhapus = "delete from tbbayar_spp where ID_spp=?";
            PreparedStatement hapus = this.koneksi.prepareStatement(sqlhapus);
            hapus.setInt(1, id);

            int jumlah = hapus.executeUpdate();
            hapus.close();
            if (jumlah > 0) {
                return true;
            }
            JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            return false;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
    }
}
