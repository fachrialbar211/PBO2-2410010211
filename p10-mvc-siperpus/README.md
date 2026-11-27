# PBO2-2410010211
# Nama :Fachri Albar
# NPM :2410010211
# Kelas :5A REG PAGI BJM

## Jawaban Eksperimen Praktikum 6

1. **Mengganti `BukuDaoMemori.denganContoh()` menjadi `new BukuDaoMemori()` di `AplikasiBuku`:**
   - **Yang tampil saat aplikasi dibuka:** Tabel buku tampil dalam keadaan kosong (`Menampilkan 0 buku`) karena konstruktor `new BukuDaoMemori()` hanya membuat `ArrayList` kosong tanpa mengisi data buku contoh awal.
   - **Kelas yang perlu diubah:** Hanya kelas **`AplikasiBuku`** saja. Kelas `BukuController`, `PanelBuku`, maupun `BukuTableModel` tidak perlu diubah karena mereka bergantung pada interface `BukuDao` (prinsip *loose coupling*).

2. **Menambahkan buku berkode `PBO-001` (kode duplikat):**
   - **Yang terjadi:** Ketika tombol Simpan ditekan, muncul pesan kesalahan (`JOptionPane`) bahwa kode buku `PBO-001` sudah terdaftar (duplikat) dan data tidak disimpan ke dalam DAO.
   - **Isi dialog yang muncul kembali setelah pesan kesalahan:** Dialog `DialogBuku` dibuka kembali dengan seluruh isian yang sebelumnya diketikkan pengguna (Kode, Judul, Penulis, Tahun terbit, dan Stok) tetap terisi utuh seperti semula, sehingga pengguna tidak perlu mengetik ulang dari awal dan cukup memperbaiki bagian kode yang bentrok.

3. **Memindahkan pemanggilan `dao.hapus` ke dalam `PanelBuku`:**
   - **Kelas yang sekarang harus diimpor oleh `PanelBuku`:** Kelas **`BukuDao`** (dari package `id.ac.uniska.pbo2.siperpus.dao`), serta objek referensi `BukuDao` harus dikirimkan ke `PanelBuku`.
   - **Mengapa melanggar pola MVC:** Dalam arsitektur **MVC (Model-View-Controller)**, kelas **View** (`PanelBuku`) hanya bertanggung jawab menampilkan komponen antarmuka pengguna (UI) dan menangkap input visual, tidak boleh mengakses lapisan akses data (**DAO**) atau menjalankan logika bisnis secara langsung. Manipulasi data ke DAO adalah tanggung jawab **Controller** (`BukuController`), sehingga memindahkannya ke `PanelBuku` merusak pemisahan tugas (*separation of concerns*) dan membuat View bergantung langsung pada penyimpanan data.

4. **Menambahkan method `List<Buku> stokHabis();` pada interface `BukuDao`:**
   - **Kelas yang langsung gagal dikompilasi:** Kelas **`BukuDaoMemori`**.
   - **Mengapa:** Karena `BukuDaoMemori` mengimplementasikan interface `BukuDao` (`implements BukuDao`) dan bukan merupakan kelas abstrak (`abstract`), maka `BukuDaoMemori` wajib meng-override dan menyediakan implementasi untuk seluruh kontrak method yang dideklarasikan di dalam interface `BukuDao`.

5. **Menambahkan tombol `Cetak` ke `tombolPanel` di `PanelBuku` tanpa membuat event:**
   - **Kelas yang perlu diubah agar tombol melakukan sesuatu:**
     1. **`PanelBuku`**: Menambahkan method *getter* (misalnya `public JButton getCetakButton()`) agar tombol `Cetak` dapat diakses dari luar kelas View.
     2. **`BukuController`**: Menambahkan *ActionListener* pada tombol tersebut (misalnya `view.getCetakButton().addActionListener(e -> cetakBuku());`) beserta method logika cetaknya.
   - **Mengapa bukan `PanelBuku`:** Karena dalam pola **MVC**, `PanelBuku` bertindak sebagai **View** yang murni bertugas mengatur tata letak tampilan. Penanganan alur aksi pengguna (*event handling* yang memproses data) merupakan tanggung jawab **`BukuController`** agar logika aplikasi terpusat dan terpisah dari kode antarmuka grafis.

   ## Pertanyaan Refleksi

1. **Perbedaan garis *inheritance* dan *realization* pada *class diagram*:**
   - ***Inheritance* (Generalisasi):** Digambarkan dengan **garis lurus (utuh)** dengan ujung segitiga kosong mengarah ke *superclass* (`extends`). Relasi ini menunjukkan pewarisan atribut dan perilaku dari kelas induk ke kelas anak (contoh: `PanelBuku` mewarisi `JPanel`).
   - ***Realization* (Implementasi):** Digambarkan dengan **garis putus-putus** dengan ujung segitiga kosong mengarah ke *interface* (`implements`). Relasi ini menunjukkan bahwa suatu kelas wajib mengimplementasikan seluruh kontrak method yang didefinisikan oleh *interface* (contoh: `BukuDaoMemori` mengimplementasikan `BukuDao`).

2. **Mengapa atribut `dao` pada `BukuController` bertipe `BukuDao`, bukan `BukuDaoMemori`:**
   - Agar `BukuController` bergantung pada abstraksi (*interface* `BukuDao`) dan tidak terikat pada satu jenis implementasi penyimpanan tertentu (*loose coupling*). Dengan cara ini, jika mekanisme penyimpanan diubah (misalnya dari memori menjadi database MySQL), kode di dalam `BukuController` tidak perlu diubah sama sekali selama implementasi baru tersebut tetap mengimplementasikan `BukuDao`.

3. **Tanggung jawab yang tidak boleh ada di kelas *View*:**
   - **Akses langsung ke lapisan data / DAO atau database** (seperti memanggil `dao.simpan()`, `dao.hapus()`, atau menjalankan query SQL).
   - **Logika bisnis dan alur kontrol aplikasi** (seperti pengecekan duplikasi data di penyimpanan, pengolahan transaksi, atau pengambilan keputusan alur navigasi antar-layar yang seharusnya ditangani oleh *Controller*).

4. **Relasi dan *multiplicity* yang paling penting pada topik kelompok:**
   - *(Sesuaikan dengan topik kelompokmu, misalnya untuk sistem perpustakaan/peminjaman)*: Relasi **asosiasi/agregasi** antara **`Anggota` dan `Peminjaman`** dengan *multiplicity* **`1` ke `0..*`** (satu anggota dapat melakukan nol atau banyak transaksi peminjaman), serta relasi antara **`Peminjaman` dan `Buku`** dengan *multiplicity* **`0..*` ke `1..*`** (satu transaksi peminjaman mencakup satu atau beberapa buku).

5. **Jika penyimpanan diganti MySQL, kelas mana saja yang perlu diubah:**
   - **Membuat kelas implementasi DAO baru** (misalnya `BukuDaoMySql implements BukuDao`) untuk menangani koneksi JDBC dan perintah SQL (`INSERT`, `UPDATE`, `DELETE`, `SELECT`).
   - **Mengubah kelas `AplikasiBuku`** (titik awal aplikasi) untuk mengganti instansiasi objek DAO dari `BukuDaoMemori` menjadi `BukuDaoMySql`.
   - Kelas `Buku`, `BukuDao`, `BukuController`, `PanelBuku`, `DialogBuku`, dan `BukuTableModel` **tidak perlu diubah**.

## Deklarasi Penggunaan AI

Saya menggunakan Gemini hanya untuk membantu memperbaiki tata bahasa dan susunan kata pada penulisan dokumen `README.md` agar sesuai dengan kaidah bahasa Indonesia yang baku (KBBI).