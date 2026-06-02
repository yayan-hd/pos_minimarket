// src/model/Kasir.java
package model;

import java.time.LocalDate;

public class Kasir {
    private int idKasir;
    private String namaKasir;
    private String username;
    private String passwordHash;
    private String role;
    private LocalDate tanggalBergabung;
    
    // Constructors
    public Kasir() {}
    
    public Kasir(int idKasir, String namaKasir, String username, String role) {
        this.idKasir = idKasir;
        this.namaKasir = namaKasir;
        this.username = username;
        this.role = role;
    }
    
    // Getters and Setters
    public int getIdKasir() { return idKasir; }
    public void setIdKasir(int idKasir) { this.idKasir = idKasir; }
    
    public String getNamaKasir() { return namaKasir; }
    public void setNamaKasir(String namaKasir) { this.namaKasir = namaKasir; }
    
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    
    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }
    
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    
    public LocalDate getTanggalBergabung() { return tanggalBergabung; }
    public void setTanggalBergabung(LocalDate tanggalBergabung) { this.tanggalBergabung = tanggalBergabung; }
}
