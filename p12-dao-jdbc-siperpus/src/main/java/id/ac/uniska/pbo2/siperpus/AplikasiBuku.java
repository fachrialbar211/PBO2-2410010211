/*
 * Identitas Mahasiswa: Fachri Albar
 * NPM: 2410010211
 * Praktikum PBO 2 - Pertemuan 12
 */

package id.ac.uniska.pbo2.siperpus;

import com.formdev.flatlaf.FlatLightLaf;
import id.ac.uniska.pbo2.siperpus.controller.BukuController;
import id.ac.uniska.pbo2.siperpus.dao.BukuDao;
import id.ac.uniska.pbo2.siperpus.dao.jdbc.BukuDaoJdbc;
import id.ac.uniska.pbo2.siperpus.view.JendelaBuku;
import javax.swing.SwingUtilities;

/** Titik awal aplikasi SiPerpus dengan penyimpanan MySQL melalui BukuDaoJdbc. */
public class AplikasiBuku {
    public static void main(String[] args) {
        FlatLightLaf.setup();
        SwingUtilities.invokeLater(() -> {
            BukuDao dao = new BukuDaoJdbc();
            JendelaBuku jendela = new JendelaBuku();
            jendela.setTitle("SiPerpus: Data Buku (MySQL)");
            new BukuController(dao, jendela.getPanelBuku());
            jendela.setLocationRelativeTo(null);
            jendela.setVisible(true);
        });
    }
}
