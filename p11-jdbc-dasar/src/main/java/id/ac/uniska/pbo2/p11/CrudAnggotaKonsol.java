package id.ac.uniska.pbo2.p11;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;

public class CrudAnggotaKonsol {

    public static void main(String[] args) throws SQLException {
        tampilkanSemua();

        int id = tambah("2410099999", "Anggota Uji", "Teknik Informatika",
                "uji@contoh.com");
        System.out.println("Anggota baru disimpan dengan id " + id);

        cariNama("uji");
        ubahEmail("2410099999", "anggota.uji@contoh.com");
        cariNama("Anggota Uji");

        hapusNpm("2410099999");
        tampilkanSemua();

        // Percobaan menghapus anggota yang masih mempunyai data peminjaman.
        try {
            hapusNpm("2410010001");
        } catch (SQLException e) {
            System.out.println("\nPenghapusan anggota 2410010001 ditolak MySQL: "
                    + e.getMessage());
            System.out.println("Penyebabnya: anggota tersebut masih dirujuk "
                    + "foreign key pada tabel peminjaman, sehingga MySQL "
                    + "menolak penghapusan agar data peminjaman tidak yatim.");
        }
    }

    static int tambah(String npm, String nama, String prodi, String email)
            throws SQLException {
        String sql = "INSERT INTO anggota (npm, nama, prodi, email) "
                + "VALUES (?, ?, ?, ?)";
        try (Connection conn = KoneksiDatabase.buka();
                PreparedStatement ps = conn.prepareStatement(sql,
                        Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, npm);
            ps.setString(2, nama);
            ps.setString(3, prodi);
            if (email == null) {
                ps.setNull(4, Types.VARCHAR);
            } else {
                ps.setString(4, email);
            }
            ps.executeUpdate();

            try (ResultSet kunci = ps.getGeneratedKeys()) {
                kunci.next();
                return kunci.getInt(1);
            }
        }
    }

    /* menampilkan semua anggota diurutkan berdasarkan NPM */
    static void tampilkanSemua() throws SQLException {
        String sql = "SELECT npm, nama, prodi FROM anggota ORDER BY npm";
        try (Connection conn = KoneksiDatabase.buka();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            System.out.println("\nDaftar anggota:");
            while (rs.next()) {
                System.out.printf("%-10s %-20s %s%n",
                        rs.getString("npm"),
                        rs.getString("nama"),
                        rs.getString("prodi"));
            }
        }
    }

    /* mencari nama yang mengandung kata tertentu. */
    static void cariNama(String kata) throws SQLException {
        String sql = "SELECT npm, nama, prodi, email FROM anggota "
                + "WHERE nama LIKE ? ORDER BY npm";
        try (Connection conn = KoneksiDatabase.buka();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + kata + "%");
            try (ResultSet rs = ps.executeQuery()) {
                System.out.println("\nHasil pencarian \"" + kata + "\":");
                while (rs.next()) {
                    System.out.printf(" %-10s %-20s %-20s %s%n",
                            rs.getString("npm"),
                            rs.getString("nama"),
                            rs.getString("prodi"),
                            rs.getString("email"));
                }
            }
        }
    }

    /* mengubah email berdasarkan NPM dan melaporkan jumlah baris yang berubah. */
    static void ubahEmail(String npm, String email) throws SQLException {
        String sql = "UPDATE anggota SET email = ? WHERE npm = ?";
        try (Connection conn = KoneksiDatabase.buka();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            if (email == null) {
                ps.setNull(1, Types.VARCHAR);
            } else {
                ps.setString(1, email);
            }
            ps.setString(2, npm);
            int baris = ps.executeUpdate();
            System.out.println("\nEmail diubah, baris terpengaruh: " + baris);
        }
    }

    /* menghapus anggota berdasarkan NPM. */
    static void hapusNpm(String npm) throws SQLException {
        String sql = "DELETE FROM anggota WHERE npm = ?";
        try (Connection conn = KoneksiDatabase.buka();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, npm);
            int baris = ps.executeUpdate();
            System.out.println("\nAnggota " + npm
                    + " dihapus, baris terpengaruh: " + baris);
        }
    }
}
