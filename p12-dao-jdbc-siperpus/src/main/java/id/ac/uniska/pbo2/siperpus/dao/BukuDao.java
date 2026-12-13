package id.ac.uniska.pbo2.siperpus.dao;

import id.ac.uniska.pbo2.siperpus.model.Buku;
import java.util.List;

/**
 * Daftar operasi data buku yang dibutuhkan aplikasi.
 * Kelas lain hanya mengenal interface ini, sehingga penyimpanan dapat
 * diganti dari memori ke MySQL tanpa mengubah view dan controller.
 */
public interface BukuDao {

    /** Semua buku, urut berdasarkan kode. */
    List<Buku> semua();

    /** Buku yang kode, judul, atau penulisnya mengandung kata kunci. */
    List<Buku> cari(String kataKunci);

    /** Buku dengan id tersebut, atau null jika tidak ada. */
    Buku cariId(int id);

    /** Buku dengan kode tersebut, atau null jika tidak ada. */
    Buku cariKode(String kode);

    /** Menyimpan buku baru dan mengembalikannya beserta id barunya. */
    Buku tambah(Buku buku);

    /** Mengubah buku yang sudah ada berdasarkan id-nya. */
    void ubah(Buku buku);

    /** Menghapus buku berdasarkan id-nya. */
    void hapus(int id);
}
