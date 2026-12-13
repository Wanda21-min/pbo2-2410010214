package id.ac.uniska.pbo2.siperpus.dao;

import id.ac.uniska.pbo2.siperpus.model.Buku;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Implementasi BukuDao yang menyimpan buku di List (Pertemuan 10).
 * Data hilang saat aplikasi ditutup. Sejak Pertemuan 12 digantikan
 * BukuDaoJdbc, tetapi kelas ini tetap berguna untuk pengujian dan
 * untuk eksperimen mengganti kembali penyimpanan ke memori.
 */
public class BukuDaoMemori implements BukuDao {

    private final List<Buku> data = new ArrayList<>();
    private int idBerikutnya = 1;

    /** DAO memori yang sudah berisi data contoh seperti di database. */
    public static BukuDaoMemori denganContoh() {
        BukuDaoMemori dao = new BukuDaoMemori();
        dao.tambah(new Buku("PBO-001", "Core Java Fundamentals", "Cay S. Horstmann", 2024, 2));
        dao.tambah(new Buku("PBO-002", "Java How to Program", "Paul Deitel", 2017, 1));
        dao.tambah(new Buku("RPL-001", "UML Distilled", "Martin Fowler", 2003, 2));
        dao.tambah(new Buku("RPL-002", "Clean Code", "Robert C. Martin", 2008, 1));
        dao.tambah(new Buku("HCI-001", "Don't Make Me Think", "Steve Krug", 2014, 1));
        dao.tambah(new Buku("BD-001", "Sistem Basis Data", "Abdul Kadir", 2019, 3));
        dao.tambah(new Buku("JRK-001", "Jaringan Komputer", "Andrew S. Tanenbaum", 2021, 2));
        dao.tambah(new Buku("GIT-001", "Pro Git", "Scott Chacon", 2014, 3));
        return dao;
    }

    @Override
    public List<Buku> semua() {
        List<Buku> hasil = new ArrayList<>(data);
        hasil.sort(Comparator.comparing(Buku::kode));
        return hasil;
    }

    @Override
    public List<Buku> cari(String kataKunci) {
        String kata = kataKunci.toLowerCase();
        List<Buku> hasil = new ArrayList<>();
        for (Buku buku : semua()) {
            if (buku.kode().toLowerCase().contains(kata)
                    || buku.judul().toLowerCase().contains(kata)
                    || buku.penulis().toLowerCase().contains(kata)) {
                hasil.add(buku);
            }
        }
        return hasil;
    }

    @Override
    public Buku cariId(int id) {
        for (Buku buku : data) {
            if (buku.id() == id) {
                return buku;
            }
        }
        return null;
    }

    @Override
    public Buku cariKode(String kode) {
        for (Buku buku : data) {
            if (buku.kode().equalsIgnoreCase(kode)) {
                return buku;
            }
        }
        return null;
    }

    @Override
    public Buku tambah(Buku buku) {
        Buku tersimpan = buku.denganId(idBerikutnya++);
        data.add(tersimpan);
        return tersimpan;
    }

    @Override
    public void ubah(Buku buku) {
        for (int i = 0; i < data.size(); i++) {
            if (data.get(i).id() == buku.id()) {
                data.set(i, buku);
                return;
            }
        }
    }

    @Override
    public void hapus(int id) {
        data.removeIf(buku -> buku.id() == id);
    }
}
