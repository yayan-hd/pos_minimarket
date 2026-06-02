// src/model/Penjualan.java
package model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Penjualan {
    private int idPenjualan;
    private LocalDateTime tanggal;
    private int idKasir;
    private BigDecimal totalHarga;
    private BigDecimal bayar;
    private BigDecimal kembalian;
    private String status;
    private String namaKasir;
    private List<DetailPenjualan> details = new ArrayList<>();
    
    public Penjualan() {
        this.totalHarga = BigDecimal.ZERO;
        this.bayar = BigDecimal.ZERO;
        this.kembalian = BigDecimal.ZERO;
    }
    
    // Getters and Setters
    public int getIdPenjualan() { return idPenjualan; }
    public void setIdPenjualan(int idPenjualan) { this.idPenjualan = idPenjualan; }
    
    public LocalDateTime getTanggal() { return tanggal; }
    public void setTanggal(LocalDateTime tanggal) { this.tanggal = tanggal; }
    
    public int getIdKasir() { return idKasir; }
    public void setIdKasir(int idKasir) { this.idKasir = idKasir; }
    
    public BigDecimal getTotalHarga() { return totalHarga; }
    public void setTotalHarga(BigDecimal totalHarga) { this.totalHarga = totalHarga; }
    
    public BigDecimal getBayar() { return bayar; }
    public void setBayar(BigDecimal bayar) { this.bayar = bayar; }
    
    public BigDecimal getKembalian() { return kembalian; }
    public void setKembalian(BigDecimal kembalian) { this.kembalian = kembalian; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public String getNamaKasir() { return namaKasir; }
    public void setNamaKasir(String namaKasir) { this.namaKasir = namaKasir; }
    
    public List<DetailPenjualan> getDetails() { return details; }
    public void setDetails(List<DetailPenjualan> details) { this.details = details; }
    
    public void addDetail(DetailPenjualan detail) { this.details.add(detail); }
}
