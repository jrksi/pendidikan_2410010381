package pendidikan_2410010381;

import crud.logicCrud;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

// Kelas ini untuk uji coba koneksi dan CRUD lewat konsol.
// Untuk menjalankan aplikasi dengan tampilan, jalankan frame.Login.
public class db_akademik_tk {

    public static void main(String[] args) throws SQLException {
        logicCrud crud = new logicCrud();

        // Data contoh. Dicek dulu dengan duplicateKey supaya
        // program boleh dijalankan berulang kali tanpa data ganda.
        // Akun admin untuk login: username admin, password admin123
        if (!crud.duplicateKey("tblogin", "username", "admin")) {
            crud.simpanLogin("admin", "admin123");
        }
        if (!crud.duplicateKey("tbsiswa", "nama", "Naura Nafisah")) {
            crud.simpanSiswa("Naura Nafisah", "Perempuan", "Jakarta, 23 Maret 2016",
                    "Bambang Sutia", "Jl. Kebagusan Raya Gg. Sawo", "087737782430");
        }
        if (!crud.duplicateKey("tbguru", "nama", "Nurul Fajariah")) {
            crud.simpanGuru("Nurul Fajariah", "Perempuan", "Jakarta, 22 Agustus 1990",
                    "Jl. Kebagusan Raya", "087737782431");
        }

        System.out.println(crud.duplicateKey("tblogin", "username", "admin"));
        System.out.println(crud.duplicateKey("tblogin", "username", "ngasal"));

        Statement stmt = crud.getKoneksi().createStatement();
        ResultSet hasil = stmt.executeQuery("select * from tbsiswa");
        while (hasil.next()) {
            System.out.println(hasil.getString("ID_siswa") + "  "
                    + hasil.getString("nama"));
        }
        hasil.close();
        stmt.close();

        crud.tutupKoneksi();
    }

}
