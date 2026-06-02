// src/model/DetailPenjualan.java
package model;

import java.math.BigDecimal;

public class DetailPenjualan {
    private int idDetailPenjualan;
    private int idPenjualan;
    private int idProduk;
    private int qty;
    private BigDecimal hargaSaatTransaksi;
    private BigDecimal subtotal;
    
    // Extra for display
    private String namaProduk;
    private String kodeBarang;
    
    public DetailPenjualan() {}
    
    public DetailPenjualan(int idProduk, String kodeBarang, String namaProduk, 
                           int qty, BigDecimal harga) {
        this.idProduk = idProduk;
        this.kodeBarang = kodeBarang;
        this.namaProduk = namaProduk;
        this.qty = qty;
        this.hargaSaatTransaksi = harga;
        this.subtotal = harga.multiply(BigDecimal.valueOf(qty));
    }
    
    // Getters and Setters
    public int getIdDetailPenjualan() { return idDetailPenjualan; }
    public void setIdDetailPenjualan(int idDetailPenjualan) { this.idDetailPenjualan = idDetailPenjualan; }
    
    public int getIdPenjualan() { return idPenjualan; }
    public void setIdPenjualan(int idPenjualan) { this.idPenjualan = idPenjualan; }
    
    public int getIdProduk() { return idProduk; }
    public void setIdProduk(int idProduk) { this.idProduk = idProduk; }
    
    public int getQty() { return qty; }
    public void setQty(int qty) { 
        this.qty = qty; 
        this.subtotal = hargaSaatTransaksi.multiply(BigDecimal.valueOf(qty));
    }
    
    public BigDecimal getHargaSaatTransaksi() { return hargaSaatTransaksi; }
    public void setHargaSaatTransaksi(BigDecimal hargaSaatTransaksi) { 
        this.hargaSaatTransaksi = hargaSaatTransaksi; 
    }
    
    public BigDecimal getSubtotal() { return subtotal; }
    public void setSubtotal(BigDecimal subtotal) { this.subtotal = subtotal; }
    
    public String getNamaProduk() { return namaProduk; }
    public void setNamaProduk(String namaProduk) { this.namaProduk = namaProduk; }
    
    public String getKodeBarang() { return kodeBarang; }
    public void setKodeBarang(String kodeBarang) { this.kodeBarang = kodeBarang; }
}
