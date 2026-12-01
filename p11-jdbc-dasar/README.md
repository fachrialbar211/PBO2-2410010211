# PBO2-2410010211
* **Nama:** Fachri Albar
* **NPM:** 2410010211
* **Kelas:** 5A REG PAGI BJM
# Tugas 11 - Akses Database dengan JDBC (`p11-jdbc-dasar`)

## 1. Tangkapan Layar Keluaran `CrudAnggotaKonsol`

![Output CrudAnggotaKonsol](output-crud-anggota.png)

## 2. Jawaban Eksperimen Praktikum 6

1. **Laragon dihentikan (`Stop`) lalu `UjiKoneksi` dijalankan:**
   Program gagal terhubung dan memunculkan `com.mysql.cj.jdbc.exceptions.CommunicationsException: Communications link failure` karena layanan server database MySQL di Laragon sedang tidak aktif sehingga JDBC tidak menemukan server yang mendengarkan pada `localhost:3306`.
2. **Nama `config.properties` diubah menjadi `config.txt` lalu `UjiKoneksi` dijalankan:**
   Terjadi `java.io.FileNotFoundException: config.properties (The system cannot find the file specified)` yang dilempar dari method `KoneksiDatabase.buka()` saat `FileInputStream` mencoba membaca file `config.properties`.
3. **Di `CrudBukuKonsol`, kode `PBO-101` diubah menjadi `PBO-001`:**
   Perintah `INSERT` ditolak dengan `java.sql.SQLIntegrityConstraintViolationException: Duplicate entry 'PBO-001' for key 'buku.kode'`. Constraint yang bekerja adalah **UNIQUE constraint** pada kolom `kode` di tabel `buku` yang mencegah adanya dua data buku dengan kode yang sama.
4. **Di method `cariJudul`, baris `ps.setString(1, "%" + kata + "%")` dihapus:**
   Muncul `java.sql.SQLException: No value specified for parameter 1` karena tanda tanya (`?`) pertama pada query `SELECT` belum diisi nilainya sebelum perintah `ps.executeQuery()` dijalankan.

   ## 3. Jawaban Pertanyaan Refleksi

1. **Perbedaan `executeQuery` dan `executeUpdate`:**
   `executeQuery()` digunakan untuk menjalankan perintah SQL pengambilan data (`SELECT`) dan mengembalikan objek `ResultSet` yang berisi baris-baris data hasil query. Sementara `executeUpdate()` digunakan untuk perintah SQL yang mengubah isi atau struktur data (`INSERT`, `UPDATE`, `DELETE`) dan mengembalikan nilai `int` berupa jumlah baris yang terpengaruh.
2. **Mengapa nomor parameter `PreparedStatement` dimulai dari 1 dan tidak mengikuti urutan kolom tabel:**
   Dalam spesifikasi JDBC, penomoran parameter menggunakan indeks berbasis 1 (*1-based indexing*) dan dihitung berdasarkan urutan kemunculan placeholder tanda tanya (`?`) di dalam query SQL yang ditulis, bukan urutan fisik kolom pada tabel di database (karena tidak semua kolom selalu disertakan atau urutannya bisa berbeda di klausa `WHERE`).
3. **Mengapa input `admin' --` dapat membuat login tembus:**
   Jika query SQL dirangkai menggunakan penggabungan string biasa (`+`), karakter petik tunggal (`'`) pada `admin'` menutup nilai string username lebih awal di dalam sintaks SQL, lalu karakter `-- ` (diikuti spasi) dibaca database sebagai awal komentar sehingga bagian pengecekan password di belakangnya diabaikan sepenuhnya.
4. **Akibat jika `Connection` tidak pernah ditutup pada aplikasi yang berjalan lama:**
   Akan terjadi kebocoran koneksi (*connection leak*) yang menyebabkan sesi koneksi aktif terus menumpuk di server database hingga mencapai batas maksimum (`max_connections`), sehingga aplikasi menjadi lambat, gagal melayani permintaan koneksi baru (`Too many connections`), atau kehabisan memori.
5. **Mengapa kredensial database tidak boleh ditulis di dalam kode:**
   Menulis username dan password langsung di dalam kode sumber (*hardcoded*) berisiko membocorkan informasi sensitif apabila kode diunggah ke repositori seperti GitHub, sekaligus menyulitkan penyesuaian konfigurasi saat aplikasi dipindahkan ke komputer atau server lain karena harus mengubah dan mengompilasi ulang kode program.

## 4. Deklarasi Penggunaan AI

* **Alat yang digunakan:** Gemini (Google AI)
* **Keperluan penggunaan:** Digunakan hanya untuk membantu menyusun dan merapikan tata bahasa penulisan dokumentasi pada file `README.md` agar tersusun dengan baik dan benar.

