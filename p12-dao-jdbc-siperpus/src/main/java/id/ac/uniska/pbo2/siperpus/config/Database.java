/*
 * Identitas Mahasiswa: Fachri Albar
 * NPM: 2410010211
 * Praktikum PBO 2 - Pertemuan 12
 */

package id.ac.uniska.pbo2.siperpus.config;

import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Satu-satunya kelas yang bertanggung jawab membuka koneksi MySQL.
 * Konfigurasi dibaca dari config.properties di direktori kerja proyek.
 */
public final class Database {
    private static final Path FILE_KONFIGURASI = Path.of("config.properties");

    private Database() {
        // Kelas utilitas.
    }

    public static Connection buka() throws SQLException {
        Properties konfigurasi = bacaKonfigurasi();
        String url = konfigurasi.getProperty("db.url");
        String user = konfigurasi.getProperty("db.user");
        String password = konfigurasi.getProperty("db.password", "");

        if (url == null || url.isBlank() || user == null || user.isBlank()) {
            throw new SQLException("db.url dan db.user wajib diisi pada config.properties.");
        }
        return DriverManager.getConnection(url, user, password);
    }

    private static Properties bacaKonfigurasi() throws SQLException {
        if (!Files.exists(FILE_KONFIGURASI)) {
            throw new SQLException("File config.properties tidak ditemukan. "
                    + "Salin config.example.properties menjadi config.properties.");
        }

        Properties konfigurasi = new Properties();
        try (Reader reader = Files.newBufferedReader(FILE_KONFIGURASI)) {
            konfigurasi.load(reader);
        } catch (IOException e) {
            throw new SQLException("Gagal membaca config.properties.", e);
        }
        return konfigurasi;
    }
}
