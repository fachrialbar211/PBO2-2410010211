-- Identitas: Fachri Albar | NPM: 2410010211
-- Database praktikum PBO 2 Pertemuan 12

CREATE DATABASE IF NOT EXISTS pbo2_perpustakaan
  CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE pbo2_perpustakaan;

CREATE TABLE IF NOT EXISTS buku (
    id INT AUTO_INCREMENT PRIMARY KEY,
    kode VARCHAR(20) NOT NULL UNIQUE,
    judul VARCHAR(150) NOT NULL,
    penulis VARCHAR(120) NOT NULL,
    tahun INT NOT NULL,
    stok INT NOT NULL DEFAULT 0,
    CONSTRAINT chk_buku_tahun CHECK (tahun >= 1900),
    CONSTRAINT chk_buku_stok CHECK (stok >= 0)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS peminjaman (
    id INT AUTO_INCREMENT PRIMARY KEY,
    buku_id INT NOT NULL,
    nama_peminjam VARCHAR(120) NOT NULL,
    tanggal_pinjam DATE NOT NULL,
    CONSTRAINT fk_peminjaman_buku
      FOREIGN KEY (buku_id) REFERENCES buku(id)
      ON UPDATE CASCADE ON DELETE RESTRICT
) ENGINE=InnoDB;

INSERT INTO buku (kode, judul, penulis, tahun, stok) VALUES
('BD-001', 'Sistem Basis Data', 'Abdul Kadir', 2019, 3),
('GIT-001', 'Pro Git', 'Scott Chacon', 2014, 3),
('HCI-001', 'Don''t Make Me Think', 'Steve Krug', 2014, 1),
('RPL-001', 'Jaringan Komputer', 'Andrew S. Tanenbaum', 2021, 2),
('PBO-001', 'Core Java Fundamentals', 'Cay S. Horstmann', 2024, 2)
ON DUPLICATE KEY UPDATE
judul = VALUES(judul), penulis = VALUES(penulis),
tahun = VALUES(tahun), stok = VALUES(stok);

-- Riwayat ini membuat penghapusan buku PBO-001 ditolak oleh foreign key.
INSERT INTO peminjaman (buku_id, nama_peminjam, tanggal_pinjam)
SELECT id, 'Contoh Peminjam', CURRENT_DATE
FROM buku WHERE kode = 'PBO-001'
AND NOT EXISTS (
    SELECT 1 FROM peminjaman p
    WHERE p.buku_id = buku.id AND p.nama_peminjam = 'Contoh Peminjam'
);
