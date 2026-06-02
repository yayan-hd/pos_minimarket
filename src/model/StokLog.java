// src/model/StokLog.java
package model;

import java.time.LocalDateTime;

public class StokLog {
    private int idStokLog;
    private int idProduk;
    private int idKasir;
    private LocalDateTime tanggal;
    private String jenisMutasi;
    private int qtySebelum;
    private int qtyPerubahan;
    private int qtySesudah;
    private String sumberReferensi;
    private String keterangan;
    
    // Extra for display
    private String namaProduk;
    private String kodeBarang;
    private String namaKasir;
    
    public StokLog() {}
    
    // Getters and Setters
    public int getIdStokLog() { return idStokLog; }
    public void setIdStokLog(int idStokLog) { this.idStokLog = idStokLog; }
    
    public int getIdProduk() { return idProduk; }
    public void setIdProduk(int idProduk) { this.idProduk = idProduk; }
    
    public int getIdKasir() { return idKasir; }
    public void setIdKasir(int idKasir) { this.idKasir = idKasir; }
    
    public LocalDateTime getTanggal() { return tanggal; }
    public void setTanggal(LocalDateTime tanggal) { this.tanggal = tanggal; }
    
    public String getJenisMutasi() { return jenisMutasi; }
    public void setJenisMutasi(String jenisMutasi) { this.jenisMutasi = jenisMutasi; }
    
    public int getQtySebelum() { return qtySebelum; }
    public void setQtySebelum(int qtySebelum) { this.qtySebelum = qtySebelum; }
    
    public int getQtyPerubahan() { return qtyPerubahan; }
    public void setQtyPerubahan(int qtyPerubahan) { this.qtyPerubahan = qtyPerubahan; }
    
    public int getQtySesudah() { return qtySesudah; }
    public void setQtySesudah(int qtySesudah) { this.qtySesudah = qtySesudah; }
    
    public String getSumberReferensi() { return sumberReferensi; }
    public void setSumberReferensi(String sumberReferensi) { this.sumberReferensi = sumberReferensi; }
    
    public String getKeterangan() { return keterangan; }
    public void setKeterangan(String keterangan) { this.keterangan = keterangan; }
    
    public String getNamaProduk() { return namaProduk; }
    public void setNamaProduk(String namaProduk) { this.namaProduk = namaProduk; }
    
    public String getKodeBarang() { return kodeBarang; }
    public void setKodeBarang(String kodeBarang) { this.kodeBarang = kodeBarang; }
    
    public String getNamaKasir() { return namaKasir; }
    public void setNamaKasir(String namaKasir) { this.namaKasir = namaKasir; }
}
