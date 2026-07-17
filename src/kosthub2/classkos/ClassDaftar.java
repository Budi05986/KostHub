/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kosthub2.classkos;

/**
 *
 * @author ASUS
 */
public class ClassDaftar {
    private int idPengguna;
    private String namaLengkap;
    private String email;
    private String password;
    private String noTelepon;
    private String peran;

    // Constructor Kosong

    public ClassDaftar() {
    }
    

    // Constructor dengan parameter (tanpa id dan peran karena otomatis dari database)
    public ClassDaftar(String namaLengkap, String email, String password, String noTelepon) {    
        this.namaLengkap = namaLengkap;
        this.email = email;
        this.password = password;
        this.noTelepon = noTelepon;
    }

    // Getter dan Setter
    public int getIdPengguna() {
        return idPengguna;
    }

    public void setIdPengguna(int idPengguna) {
        this.idPengguna = idPengguna;
    }

    public String getNamaLengkap() {
        return namaLengkap;
    }

    public void setNamaLengkap(String namaLengkap) {
        this.namaLengkap = namaLengkap;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getNoTelepon() {
        return noTelepon;
    }

    public void setNoTelepon(String noTelepon) {
        this.noTelepon = noTelepon;
    }

    public String getPeran() {
        return peran;
    }

    public void setPeran(String peran) {
        this.peran = peran;
    }
    
}
