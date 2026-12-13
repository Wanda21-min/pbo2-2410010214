package id.ac.uniska.pbo2.siperpus.view;

import id.ac.uniska.pbo2.siperpus.model.Buku;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/** Menampilkan daftar Buku sebagai baris-baris JTable. */
public class BukuTableModel extends AbstractTableModel {

    private static final String[] KOLOM =
            {"Kode", "Judul", "Penulis", "Tahun", "Stok"};

    private List<Buku> data = new ArrayList<>();

    public void setData(List<Buku> dataBaru) {
        data = new ArrayList<>(dataBaru);
        fireTableDataChanged();
    }

    /** Buku pada baris tersebut, atau null jika barisnya tidak valid. */
    public Buku bukuPada(int baris) {
        if (baris < 0 || baris >= data.size()) {
            return null;
        }
        return data.get(baris);
    }

    @Override
    public int getRowCount() {
        return data.size();
    }

    @Override
    public int getColumnCount() {
        return KOLOM.length;
    }

    @Override
    public String getColumnName(int kolom) {
        return KOLOM[kolom];
    }

    @Override
    public Object getValueAt(int baris, int kolom) {
        Buku buku = data.get(baris);
        return switch (kolom) {
            case 0 -> buku.kode();
            case 1 -> buku.judul();
            case 2 -> buku.penulis();
            case 3 -> buku.tahun();
            case 4 -> buku.stok();
            default -> null;
        };
    }

    @Override
    public Class<?> getColumnClass(int kolom) {
        return (kolom == 3 || kolom == 4) ? Integer.class : String.class;
    }
}
