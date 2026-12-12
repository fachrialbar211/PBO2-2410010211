# Praktikum PBO 2 – Pertemuan 12
## Integrasi GUI dan Database dengan DAO

### Identitas Mahasiswa
- **Nama:** Fachri Albar
- **NPM:** 2410010211
- **Kelas:** 5A REG PAGI BJM
- **Mata Kuliah:** Pemrograman Berbasis Objek 2
- **Proyek:** `p12-dao-jdbc-siperpus`

---

## Jawaban Eksperimen Praktikum 6

### 1. Tambahkan satu buku, tutup aplikasi, lalu jalankan lagi. Bandingkan dengan perilaku aplikasi Pertemuan 10.

Pada aplikasi Pertemuan 12, `AplikasiBuku` menggunakan `BukuDaoJdbc`. Data buku yang ditambahkan dikirim ke database MySQL melalui perintah `INSERT`. Setelah aplikasi ditutup dan dijalankan kembali, data tetap tersedia karena tersimpan secara permanen di database.

Pada aplikasi Pertemuan 10 yang menggunakan `BukuDaoMemori`, data hanya disimpan di dalam memori aplikasi. Data yang ditambahkan akan hilang ketika aplikasi ditutup, kecuali data contoh yang dibuat ulang saat aplikasi dimulai.

### 2. Pilih buku PBO-001 lalu klik Hapus. Mengapa penghapusan ditolak, dan dari mana pesan tersebut berasal?

Penghapusan buku `PBO-001` ditolak karena buku tersebut memiliki catatan pada tabel `peminjaman`. Hubungan tersebut dijaga oleh foreign key dengan aturan `ON DELETE RESTRICT`, sehingga data buku tidak dapat dihapus selama masih menjadi referensi riwayat peminjaman.

Pesan khusus berasal dari penanganan `SQLIntegrityConstraintViolationException` pada method `hapus()` di `BukuDaoJdbc`. Exception JDBC dibungkus menjadi `DataAksesException`, kemudian ditangkap oleh method `jalankan()` pada `BukuController` dan ditampilkan melalui `PanelBuku`.

### 3. Klik Stop di Laragon, lalu klik tombol Cari. Pesan apa yang muncul? Jalankan kembali MySQL setelahnya.

Ketika MySQL dihentikan melalui Laragon, aplikasi gagal membuat koneksi saat tombol Cari ditekan. Aplikasi menampilkan pesan bahwa data buku gagal dibaca, disertai detail penyebab dari JDBC, misalnya `Communications link failure` atau pesan koneksi ditolak.

Kegagalan tersebut dibungkus sebagai `DataAksesException` oleh `BukuDaoJdbc`, lalu ditangkap oleh `BukuController`. Dengan demikian, pesan kesalahan ditampilkan kepada pengguna dan aplikasi tidak langsung berhenti. Setelah eksperimen, layanan MySQL dijalankan kembali melalui Laragon.

### 4. Di HeidiSQL, jalankan UPDATE buku SET judul = 'Pro Git Edisi 2' WHERE kode = 'GIT-001', lalu klik Cari di aplikasi. Mengapa tabel langsung berubah?

Tabel berubah karena ketika tombol Cari ditekan, aplikasi menjalankan query `SELECT` ke database MySQL melalui `BukuDaoJdbc`. Aplikasi membaca kondisi data terbaru dari database, termasuk perubahan judul yang dilakukan melalui HeidiSQL. Data hasil query kemudian ditampilkan kembali pada JTable.

Hal ini menunjukkan bahwa MySQL menjadi sumber data utama, bukan daftar buku yang hanya disimpan sementara di memori.

### 5. Ganti kembali `new BukuDaoJdbc()` menjadi `BukuDaoMemori.denganContoh()`. Apakah aplikasi masih berjalan saat MySQL mati?

Ya. Aplikasi tetap dapat berjalan ketika MySQL mati karena `BukuDaoMemori.denganContoh()` menggunakan penyimpanan di memori dan tidak membuka koneksi ke MySQL. Data contoh akan dimuat dari implementasi DAO memori.

Namun, perubahan data hanya tersimpan selama aplikasi berjalan. Data hasil tambah, ubah, atau hapus tidak disimpan secara permanen ke database dan akan hilang ketika aplikasi ditutup.

---

## Ringkasan Implementasi Praktikum

- `config/Database.java`: membaca konfigurasi dan membuka koneksi MySQL.
- `dao/DataAksesException.java`: membungkus kegagalan akses data.
- `dao/jdbc/BukuDaoJdbc.java`: implementasi interface `BukuDao` menggunakan JDBC dan `PreparedStatement`.
- `controller/BukuController.java`: menghubungkan view dengan DAO serta menangani pesan kesalahan.
- `AplikasiBuku.java`: menggunakan `BukuDaoJdbc` sebagai implementasi DAO.
- `database/pbo2_perpustakaan.sql`: membuat database, tabel buku, tabel peminjaman, data contoh, dan relasi foreign key.

## Cara Menjalankan

1. Jalankan MySQL melalui Laragon.
2. Buka HeidiSQL atau phpMyAdmin, lalu jalankan skrip `database/pbo2_perpustakaan.sql`.
3. Salin `config.example.properties` menjadi `config.properties`.
4. Sesuaikan `db.url`, `db.user`, dan `db.password` dengan konfigurasi MySQL lokal.
5. Buka proyek sebagai Maven Project di NetBeans.
6. Pastikan dependency Maven selesai diunduh.
7. Jalankan `AplikasiBuku.java`.

> Jangan mengunggah `config.properties` yang berisi kredensial lokal ke GitHub. File tersebut sudah dimasukkan ke `.gitignore`.

---

## Deklarasi Penggunaan AI

Saya menyatakan bahwa dalam pengerjaan Praktikum PBO 2 Pertemuan 12 ini, saya menggunakan **ChatGPT (OpenAI)** sebagai alat bantu untuk memahami ketentuan modul, meninjau struktur proyek, membantu menyusun dan memperbaiki implementasi kode, serta menyusun dokumentasi jawaban eksperimen.

Bantuan AI digunakan untuk:
1. Memahami penerapan pola DAO dan integrasi GUI dengan database MySQL melalui JDBC.
2. Membantu meninjau pemisahan tanggung jawab Model, View, Controller, dan DAO.
3. Membantu menyusun implementasi koneksi database, `PreparedStatement`, pemetaan `ResultSet`, serta penanganan exception.
4. Membantu menyusun skrip SQL, konfigurasi contoh, dan dokumentasi jawaban eksperimen Praktikum 6.
5. Membantu memeriksa kesesuaian struktur proyek dengan ketentuan Modul Praktikum PBO 2 Pertemuan 12.

Saya bertanggung jawab untuk memeriksa, memahami, menjalankan, dan memvalidasi hasil akhir proyek serta memastikan bahwa isi laporan sesuai dengan hasil pengujian yang benar-benar dilakukan.

---

**Fachri Albar**  
**NPM 2410010211**
