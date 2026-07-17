package kosthub2.classkos; // Sesuaikan dengan nama package kamu

public class UserSession {

    private static int idPengguna;
    private static String namaPengguna;
    private static String role;

    // Getter dan Setter untuk ID
    public static int getIdPengguna() {
        return idPengguna;
    }

    public static void setIdPengguna(int id) {
        idPengguna = id;
    }

    // Getter dan Setter untuk Nama
    public static String getNamaPengguna() {
        return namaPengguna;
    }

    public static void setNamaPengguna(String nama) {
        namaPengguna = nama;
    }

    // Getter dan Setter untuk Role
    public static String getRole() {
        return role;
    }

    public static void setRole(String r) {
        role = r;
    }
}
