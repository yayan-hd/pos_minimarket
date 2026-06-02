// src/model/DetailPembelian.java
package model;

import java.math.BigDecimal;

public class DetailPembelian {
    private int idDetailPembelian;
    private int idPembelian;
    private int idProduk;
    private int qty;
    private BigDecimal hargaBeliSaatTransaksi;
    private BigDecimal subtotal;
    private String namaProduk;
    private String kodeBarang;
    
    public DetailPembelian() {}
    
    public DetailPembelian(int idProduk, String kodeBarang, String namaProduk, 
                           int qty, BigDecimal harga) {
        this.idProduk = idProduk;
        this.kodeBarang = kodeBarang;
        this.namaProduk = namaProduk;
        this.qty = qty;
        this.hargaBeliSaatTransaksi = harga;
        this.subtotal = harga.multiply(BigDecimal.valueOf(qty));
    }
    
    // Getters and Setters
    public int getIdDetailPembelian() { return idDetailPembelian; }
    public void setIdDetailPembelian(int idDetailPembelian) { this.idDetailPembelian = idDetailPembelian; }
    
    public int getIdPembelian() { return idPembelian; }
    public void setIdPembelian(int idPembelian) { this.idPembelian = idPembelian; }
    
    public int getIdProduk() { return idProduk; }
    public void setIdProduk(int idProduk) { this.idProduk = idProduk; }
    
    public int getQty() { return qty; }
    public void setQty(int qty) { 
        this.qty = qty; 
        this.subtotal = hargaBeliSaatTransaksi.multiply(BigDecimal.valueOf(qty));
    }
    
    public BigDecimal getHargaBeliSaatTransaksi() { return hargaBeliSaatTransaksi; }
    public void setHargaBeliSaatTransaksi(BigDecimal harga) { this.hargaBeliSaatTransaksi = harga; }
    
    public BigDecimal getSubtotal() { return subtotal; }
    public void setSubtotal(BigDecimal subtotal) { this.subtotal = subtotal; }
    
    public String getNamaProduk() { return namaProduk; }
    public void setNamaProduk(String namaProduk) { this.namaProduk = namaProduk; }
    
    public String getKodeBarang() { return kodeBarang; }
    public void setKodeBarang(String kodeBarang) { this.kodeBarang = kodeBarang; }
}
