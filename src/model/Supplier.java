// src/model/Supplier.java
package model;

public class Supplier {
    private int idSupplier;
    private String namaSupplier;
    private String kontakPerson;
    private String telepon;
    private String alamat;
    private String email;
    
    public Supplier() {}
    
    public Supplier(int idSupplier, String namaSupplier, String kontakPerson, 
                    String telepon, String alamat, String email) {
        this.idSupplier = idSupplier;
        this.namaSupplier = namaSupplier;
        this.kontakPerson = kontakPerson;
        this.telepon = telepon;
        this.alamat = alamat;
        this.email = email;
    }
    
    public int getIdSupplier() { return idSupplier; }
    public void setIdSupplier(int idSupplier) { this.idSupplier = idSupplier; }
    
    public String getNamaSupplier() { return namaSupplier; }
    public void setNamaSupplier(String namaSupplier) { this.namaSupplier = namaSupplier; }
    
    public String getKontakPerson() { return kontakPerson; }
    public void setKontakPerson(String kontakPerson) { this.kontakPerson = kontakPerson; }
    
    public String getTelepon() { return telepon; }
    public void setTelepon(String telepon) { this.telepon = telepon; }
    
    public String getAlamat() { return alamat; }
    public void setAlamat(String alamat) { this.alamat = alamat; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    @Override
    public String toString() { return namaSupplier; }
}
