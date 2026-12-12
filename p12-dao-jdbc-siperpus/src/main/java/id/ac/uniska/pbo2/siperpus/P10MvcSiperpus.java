/*
 * Identitas Mahasiswa: Fachri Albar
 * NPM: 2410010211
 * Praktikum PBO 2 - Pertemuan 12
 */
package id.ac.uniska.pbo2.siperpus;

import com.formdev.flatlaf.FlatLightLaf;
import id.ac.uniska.pbo2.siperpus.controller.BukuController;
import id.ac.uniska.pbo2.siperpus.dao.BukuDao;
import id.ac.uniska.pbo2.siperpus.dao.memori.BukuDaoMemori;
import id.ac.uniska.pbo2.siperpus.view.JendelaBuku;
import javax.swing.SwingUtilities;

public class P10MvcSiperpus {

    public static void main(String[] args) {
        FlatLightLaf.setup();

        SwingUtilities.invokeLater(() -> {
            BukuDao dao = new BukuDaoMemori();
            JendelaBuku jendela = new JendelaBuku();
            new BukuController(dao, jendela.getPanelBuku());

            jendela.pack();
            jendela.setLocationRelativeTo(null);
            jendela.setVisible(true);
        });
    }
}