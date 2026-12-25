package id.ac.uniska.pbo2.siperpus.view;

import id.ac.uniska.pbo2.siperpus.model.Anggota;
import id.ac.uniska.pbo2.siperpus.model.Buku;
import java.awt.Component;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JList;

/**
 * Teks pilihan pada Combo Box anggota dan buku. Tanpa renderer ini Combo Box menampilkan
 * toString() milik record, misalnya Anggota[id=1, npm=...].
 */
public class PenampilPilihan extends DefaultListCellRenderer {

    @Override
    public Component getListCellRendererComponent(JList<?> list, Object nilai, int indeks,
            boolean terpilih, boolean fokus) {
        super.getListCellRendererComponent(list, nilai, indeks, terpilih, fokus);
        if (nilai instanceof Anggota a) {
            setText(a.npm() + " - " + a.nama());
        } else if (nilai instanceof Buku b) {
            setText(b.kode() + " - " + b.judul() + " (stok " + b.stok() + ")");
        } else if (nilai == null) {
            setText(" ");
        }
        return this;
    }
}
