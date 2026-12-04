# Sistem Informasi Akademik TK Nurus Sholihah

**Tugas PBO 2 — Muhammad Jarkasi / 2410010381**

Aplikasi desktop berbasis Java yang dibuat menggunakan NetBeans dan terhubung dengan database MySQL. Aplikasi ini digunakan untuk membantu pengelolaan data akademik pada TK Nurus Sholihah, mulai dari pendataan siswa dan guru, pencatatan absensi, pengelolaan nilai, pembayaran SPP, hingga penyajian laporan.

## Jurnal Referensi

Lutfi, M., Rahayu, W., & Purwoko, H. (2023). **Perancangan Sistem Informasi Akademik pada TK Nurus Sholihah Menggunakan Java NetBeans.** *Jurnal Riset dan Aplikasi Mahasiswa Informatika (JRAMI)*, Vol. 04 No. 01, 2023.

Jurnal tersebut menjadi referensi utama dalam pengembangan aplikasi, terutama mengenai perancangan sistem informasi akademik untuk membantu proses pendataan dan administrasi sekolah. Fitur pada aplikasi ini disesuaikan dengan implementasi program yang terdapat di repository.

## Teknologi yang Digunakan

- Java
- NetBeans IDE
- Java Swing untuk antarmuka aplikasi
- MySQL sebagai database
- JDBC (Java Database Connectivity) untuk menghubungkan aplikasi dengan database

## Fitur Aplikasi

| Fitur | Keterangan |
|---|---|
| Login Admin | Admin masuk ke aplikasi menggunakan username dan password. |
| Data Siswa | Menambah, menampilkan, mencari, mengubah, dan menghapus data siswa. |
| Data Guru | Mengelola data guru, termasuk identitas dan informasi kontak. |
| Data Absensi | Mencatat dan mengelola jumlah kehadiran serta ketidakhadiran siswa. |
| Data Nilai | Mengelola nilai kehadiran, keterampilan, kerohanian, akumulasi nilai, nilai huruf, dan keterangan. |
| Pembayaran SPP | Mencatat pembayaran SPP berdasarkan tanggal dan data siswa. |
| Laporan | Menampilkan laporan data siswa, guru, absensi, nilai, dan pembayaran SPP serta menyediakan fitur cetak. |

## Database

Nama database yang digunakan adalah:

```sql
db_akademik_tk
```

Database menggunakan MySQL atau MariaDB. File database `db_akademik_tk.sql` tersedia di repository dan dapat diimpor melalui phpMyAdmin atau MySQL.

### Struktur Tabel

Database terdiri dari 6 tabel:

| Nama Tabel | Fungsi |
|---|---|
| `tblogin` | Menyimpan username dan password untuk autentikasi pengguna. |
| `tbsiswa` | Menyimpan identitas siswa, data orang tua, alamat, dan nomor telepon. |
| `tbguru` | Menyimpan identitas guru, jenis kelamin, tempat/tanggal lahir, alamat, nomor telepon, dan username. |
| `tbabsen` | Menyimpan jumlah kehadiran dan ketidakhadiran siswa beserta keterangannya. |
| `tbnilai` | Menyimpan nilai kehadiran, keterampilan, kerohanian, akumulasi nilai, nilai huruf, dan keterangan nilai. |
| `tbbayar_spp` | Menyimpan tanggal pembayaran, identitas siswa, nama siswa, dan total pembayaran SPP. |

### Rincian Kolom

**1. `tblogin`**

| Kolom | Tipe Data | Keterangan |
|---|---|---|
| `username` | `VARCHAR(30)` | Primary Key, username pengguna. |
| `password` | `VARCHAR(64)` | Password pengguna. |

**2. `tbsiswa`**

| Kolom | Tipe Data | Keterangan |
|---|---|---|
| `ID_siswa` | `INT` | Primary Key, Auto Increment. |
| `nama` | `VARCHAR(100)` | Nama siswa. |
| `jenis_kelamin` | `ENUM('Laki-Laki','Perempuan')` | Jenis kelamin siswa. |
| `ttl` | `VARCHAR(100)` | Tempat dan tanggal lahir. |
| `nama_ortu` | `VARCHAR(100)` | Nama orang tua. |
| `alamat` | `VARCHAR(200)` | Alamat siswa. |
| `no_telp` | `VARCHAR(20)` | Nomor telepon. |
| `username` | `VARCHAR(30)` | Foreign Key ke `tblogin.username`, boleh kosong. |

**3. `tbguru`**

| Kolom | Tipe Data | Keterangan |
|---|---|---|
| `ID_guru` | `INT` | Primary Key, Auto Increment. |
| `nama` | `VARCHAR(100)` | Nama guru. |
| `jk` | `ENUM('Laki-Laki','Perempuan')` | Jenis kelamin guru. |
| `ttl` | `VARCHAR(100)` | Tempat dan tanggal lahir. |
| `alamat` | `VARCHAR(200)` | Alamat guru, boleh kosong. |
| `no_telp` | `VARCHAR(20)` | Nomor telepon, boleh kosong. |
| `username` | `VARCHAR(30)` | Foreign Key ke `tblogin.username`, boleh kosong. |

**4. `tbabsen`**

| Kolom | Tipe Data | Keterangan |
|---|---|---|
| `ID_Absen` | `INT` | Primary Key, Auto Increment. |
| `ID_siswa` | `INT` | Foreign Key ke `tbsiswa.ID_siswa`. |
| `nama` | `VARCHAR(100)` | Nama siswa. |
| `jumlah_hadir` | `INT` | Jumlah kehadiran, default 0. |
| `jumlah_tidakhadir` | `INT` | Jumlah ketidakhadiran, default 0. |
| `keterangan_tidakhadir` | `TEXT` | Keterangan ketidakhadiran, boleh kosong. |

**5. `tbnilai`**

| Kolom | Tipe Data | Keterangan |
|---|---|---|
| `ID_Nilai` | `INT` | Primary Key, Auto Increment. |
| `ID_siswa` | `INT` | Foreign Key ke `tbsiswa.ID_siswa`. |
| `nama` | `VARCHAR(100)` | Nama siswa. |
| `nilai_kehadiran` | `DECIMAL(5,2)` | Nilai kehadiran, default 0. |
| `nilai_keterampilan` | `DECIMAL(5,2)` | Nilai keterampilan, default 0. |
| `nilai_kerohanian` | `DECIMAL(5,2)` | Nilai kerohanian, default 0. |
| `akumulasi` | `DECIMAL(5,2)` | Akumulasi nilai, default 0. |
| `nilai_huruf` | `CHAR(2)` | Nilai dalam bentuk huruf, boleh kosong. |
| `ket_nilai` | `VARCHAR(100)` | Keterangan nilai, boleh kosong. |

**6. `tbbayar_spp`**

| Kolom | Tipe Data | Keterangan |
|---|---|---|
| `ID_spp` | `INT` | Primary Key, Auto Increment. |
| `tgl` | `DATE` | Tanggal pembayaran. |
| `ID_siswa` | `INT` | Foreign Key ke `tbsiswa.ID_siswa`. |
| `nama` | `VARCHAR(100)` | Nama siswa. |
| `total_bayar` | `DECIMAL(12,2)` | Total pembayaran, default 0.00. |

### Relasi Antar Tabel

- `tbabsen.ID_siswa` berelasi dengan `tbsiswa.ID_siswa`.
- `tbnilai.ID_siswa` berelasi dengan `tbsiswa.ID_siswa`.
- `tbbayar_spp.ID_siswa` berelasi dengan `tbsiswa.ID_siswa`.
- `tbsiswa.username` berelasi dengan `tblogin.username`.
- `tbguru.username` berelasi dengan `tblogin.username`.

Relasi siswa ke data absensi, nilai, dan pembayaran SPP menggunakan aturan `ON DELETE CASCADE` dan `ON UPDATE CASCADE`. Artinya, penghapusan data siswa juga menghapus data terkait pada ketiga tabel tersebut. Relasi username pada data siswa dan guru menggunakan `ON DELETE SET NULL` dan `ON UPDATE CASCADE`.

### Cara Import Database

1. Jalankan MySQL melalui XAMPP atau layanan database yang digunakan.
2. Buka phpMyAdmin melalui browser.
3. Pilih menu **Import**.
4. Pilih file `db_akademik_tk.sql` dari project.
5. Jalankan proses import. File SQL tersebut akan membuat database `db_akademik_tk` beserta tabel dan relasinya.

## Cara Menjalankan Aplikasi

1. Pastikan Java JDK dan NetBeans IDE sudah terpasang.
2. Pastikan MySQL atau MariaDB sudah berjalan, misalnya melalui XAMPP.
3. Buat database dengan nama `db_akademik_tk`.
4. Import file `db_akademik_tk.sql` melalui phpMyAdmin untuk membuat database, tabel, primary key, dan foreign key.
5. Buka project `pendidikan_2410010381` melalui NetBeans.
6. Pastikan library MySQL Connector/J sudah ditambahkan ke Libraries project.
7. Periksa konfigurasi koneksi database pada class `crud.logicCrud`. Konfigurasi bawaan project adalah:
   - URL: `jdbc:mysql://localhost/db_akademik_tk`
   - Username: `root`
   - Password: kosong
8. Jalankan class `frame.Login` untuk membuka aplikasi.

Untuk pengujian koneksi dan contoh data melalui konsol, project juga menyediakan class `pendidikan_2410010381.db_akademik_tk`.

## Akun Login Awal

Class `db_akademik_tk` menyediakan proses untuk menambahkan akun admin jika username tersebut belum terdaftar:

- **Username:** `admin`
- **Password:** `admin123`

Akun awal tersebut dibuat oleh program saat class `db_akademik_tk` dijalankan dan tabel `tblogin` sudah tersedia.

## Struktur Project

```text
pendidikan_2410010381/
├── src/
│   ├── crud/
│   │   └── logicCrud.java
│   ├── frame/
│   │   ├── Login.java
│   │   ├── MenuUtama.java
│   │   ├── DataSiswa.java
│   │   ├── DataGuru.java
│   │   ├── DataAbsensi.java
│   │   ├── DataNilai.java
│   │   ├── PembayaranSPP.java
│   │   ├── Laporan.java
│   │   └── TabelUtil.java
│   └── pendidikan_2410010381/
│       └── db_akademik_tk.java
├── nbproject/
├── build.xml
└── manifest.mf
```

---
