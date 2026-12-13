# SiPerpus: Data Buku (PBO 2 Pertemuan 12)

Aplikasi Swing untuk mengelola data buku perpustakaan, terhubung ke
MySQL melalui JDBC dengan pola DAO dan MVC.

## Struktur

- `model/Buku` — data satu buku (record).
- `dao/BukuDao` — interface operasi data buku.
- `dao/BukuDaoMemori` — penyimpanan di List (Pertemuan 10, untuk pengujian).
- `dao/jdbc/BukuDaoJdbc` — penyimpanan di MySQL; seluruh SQL tabel buku
  berada di kelas ini dan memakai PreparedStatement.
- `dao/DataAksesException` — membungkus SQLException menjadi pesan yang
  dipahami pengguna.
- `config/Database` — satu-satunya tempat membuka koneksi, membaca
  `config.properties`.
- `controller/BukuController` — menghubungkan view dan DAO; setiap aksi
  dibungkus `jalankan()` agar kegagalan database menjadi pesan, bukan
  membuat aplikasi berhenti.
- `view/PanelBuku`, `view/DialogBuku`, `view/JendelaBuku`,
  `view/BukuTableModel` — tampilan.

Perpindahan dari memori ke MySQL hanya mengubah satu baris di
`AplikasiBuku`: `BukuDaoMemori.denganContoh()` menjadi
`new BukuDaoJdbc()`.

## Menjalankan

1. Nyalakan MySQL (Laragon/XAMPP) dan impor `database/pbo2_perpustakaan.sql`
   bila database `pbo2_perpustakaan` belum ada.
2. Salin `config.example.properties` menjadi `config.properties` dan
   sesuaikan isinya. File `config.properties` tidak diunggah ke GitHub.
3. Buka proyek ini di NetBeans, lalu jalankan `AplikasiBuku`
   (kelas utama `id.ac.uniska.pbo2.siperpus.AplikasiBuku`).
