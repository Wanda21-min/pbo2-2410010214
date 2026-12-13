package id.ac.uniska.pbo2.siperpus.model;

/**
 * Satu baris data buku. Dibuat sebagai record agar tidak dapat diubah
 * setelah dibuat; perubahan menghasilkan object baru.
 */
public record Buku(int id, String kode, String judul, String penulis,
                   int tahun, int stok) {

    /** Buku baru yang belum disimpan, id-nya belum diketahui (0). */
    public Buku(String kode, String judul, String penulis, int tahun, int stok) {
        this(0, kode, judul, penulis, tahun, stok);
    }

    /** Salinan buku ini dengan id hasil penyimpanan di database. */
    public Buku denganId(int idBaru) {
        return new Buku(idBaru, kode, judul, penulis, tahun, stok);
    }
}
