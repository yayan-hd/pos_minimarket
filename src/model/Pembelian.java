// src/model/Pembelian.java
package model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Pembelian {
    private int idPembelian;
    private LocalDateTime tanggal;
    private int idSupplier;
    private int idKasir;
    private BigDecimal total;
    private String status;
    private String namaSupplier;
    private String namaKasir;
    private List<DetailPembelian> details = new ArrayList<>();
    
    public Pembelian() {
        this.total = BigDecimal.ZERO;
    }
    
    // Getters and Setters
    public int getIdPembelian() { return idPembelian; }
    public void setIdPembelian(int idPembelian) { this.idPembelian = idPembelian; }
    
    public LocalDateTime getTanggal() { return tanggal; }
    public void setTanggal(LocalDateTime tanggal) { this.tanggal = tanggal; }
    
    public int getIdSupplier() { return idSupplier; }
    public void setIdSupplier(int idSupplier) { this.idSupplier = idSupplier; }
    
    public int getIdKasir() { return idKasir; }
    public void setIdKasir(int idKasir) { this.idKasir = idKasir; }
    
    public BigDecimal getTotal() { return total; }
    public void setTotal(BigDecimal total) { this.total = total; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public String getNamaSupplier() { return namaSupplier; }
    public void setNamaSupplier(String namaSupplier) { this.namaSupplier = namaSupplier; }
    
    public String getNamaKasir() { return namaKasir; }
    public void setNamaKasir(String namaKasir) { this.namaKasir = namaKasir; }
    
    public List<DetailPembelian> getDetails() { return details; }
    public void setDetails(List<DetailPembelian> details) { this.details = details; }
    
    public void addDetail(DetailPembelian detail) { this.details.add(detail); }
}
