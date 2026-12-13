package id.ac.uniska.pbo2.p11;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Operasi CRUD tabel anggota dengan PreparedStatement dan try-with-resources.
 * Data uji ditambahkan lalu dihapus lagi, sehingga program dapat dijalankan berulang kali.
 */
public class CrudAnggotaKonsol {

    public static void main(String[] args) throws SQLException {
        tampilkanSemua();

        // 1. Tambah anggota uji NPM 2410099999
        int id = tambah("2410099999", "Andi Wijaya", "Teknik Informatika", "andi@contoh.com");
        System.out.println("\nAnggota baru disimpan dengan id " + id);

        // 2. Cari berdasarkan kata pada nama
        cariNama("Andi");

        // 3. Ubah email berdasarkan NPM
        ubahEmail("2410099999", "andi.wijaya@contoh.com");

        // 4. Hapus anggota uji berdasarkan NPM
        hapusNpm("2410099999");

        tampilkanSemua();

        // 5. Uji coba hapus anggota 2410010001 (ditangani try-catch agar program tidak berhenti paksa)
        System.out.println("\nMencoba menghapus anggota 2410010001...");
        try {
            hapusNpm("2410010001");
        } catch (SQLException e) {
            System.out.println("Penghapusan ditolak MySQL: " + e.getMessage());
        }
    }

    /** CREATE: menyimpan anggota baru dan mengembalikan id yang dibuat MySQL. */
    static int tambah(String npm, String nama, String prodi, String email) throws SQLException {
        String sql = "INSERT INTO anggota (npm, nama, prodi, email) VALUES (?, ?, ?, ?)";
        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, npm);
            ps.setString(2, nama);
            ps.setString(3, prodi);
            ps.setString(4, email);
            ps.executeUpdate();

            try (ResultSet kunci = ps.getGeneratedKeys()) {
                kunci.next();
                return kunci.getInt(1);
            }
        }
    }

    /** READ: menampilkan NPM, nama, dan prodi semua anggota urut berdasarkan NPM. */
    static void tampilkanSemua() throws SQLException {
        String sql = "SELECT npm, nama, prodi FROM anggota ORDER BY npm";
        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            System.out.println("\nDaftar anggota:");
            while (rs.next()) {
                System.out.printf("%-12s %-22s %s%n",
                        rs.getString("npm"),
                        rs.getString("nama"),
                        rs.getString("prodi"));
            }
        }
    }

    /** READ dengan parameter: mencari anggota yang namanya mengandung kata tertentu. */
    static void cariNama(String kata) throws SQLException {
        String sql = "SELECT npm, nama, prodi, email FROM anggota WHERE nama LIKE ? ORDER BY nama";
        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + kata + "%");
            try (ResultSet rs = ps.executeQuery()) {
                System.out.println("\nHasil pencarian nama \"" + kata + "\":");
                while (rs.next()) {
                    String email = rs.getString("email");
                    System.out.printf("  %-12s %-22s %-20s (%s)%n",
                            rs.getString("npm"),
                            rs.getString("nama"),
                            rs.getString("prodi"),
                            email != null ? email : "-");
                }
            }
        }
    }

    /** UPDATE: mengubah email berdasarkan NPM dan mencetak jumlah baris terpengaruh. */
    static void ubahEmail(String npm, String emailBaru) throws SQLException {
        String sql = "UPDATE anggota SET email = ? WHERE npm = ?";
        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, emailBaru);
            ps.setString(2, npm);
            int baris = ps.executeUpdate();
            System.out.println("\nEmail diubah, baris terpengaruh: " + baris);
        }
    }

    /** DELETE: menghapus anggota berdasarkan NPM dan mencetak jumlah baris terpengaruh. */
    static void hapusNpm(String npm) throws SQLException {
        String sql = "DELETE FROM anggota WHERE npm = ?";
        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, npm);
            int baris = ps.executeUpdate();
            System.out.println("Anggota dihapus, baris terpengaruh: " + baris);
        }
    }
}
