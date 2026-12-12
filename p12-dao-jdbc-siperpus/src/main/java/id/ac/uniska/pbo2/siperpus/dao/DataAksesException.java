/*
 * Identitas Mahasiswa: Fachri Albar
 * NPM: 2410010211
 * Praktikum PBO 2 - Pertemuan 12
 */

package id.ac.uniska.pbo2.siperpus.dao;

/**
 * Exception aplikasi untuk membungkus kegagalan akses data JDBC.
 * Interface DAO tidak perlu bergantung langsung pada SQLException.
 */
public class DataAksesException extends RuntimeException {
    public DataAksesException(String pesan, Throwable penyebab) {
        super(pesan, penyebab);
    }
}
