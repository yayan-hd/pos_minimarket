// src/ui/POSPanel.java
package ui;

import dao.PenjualanDAO;
import dao.ProdukDAO;
import model.DetailPenjualan;
import model.Kasir;
import model.Penjualan;
import model.Produk;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;

public class POSPanel extends JPanel {
    private Kasir kasir;
    private JTextField txtKodeBarang, txtBayar;
    private JLabel lblTotal, lblKembalian;
    private JTable tableCart;
    private DefaultTableModel tableModel;
    private ProdukDAO produkDAO = new ProdukDAO();
    private PenjualanDAO penjualanDAO = new PenjualanDAO();
    private Penjualan currentPenjualan;
    private NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
    
    public POSPanel(Kasir kasir) {
        this.kasir = kasir;
        this.currentPenjualan = new Penjualan();
        currentPenjualan.setIdKasir(kasir.getIdKasir());
        
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Top - Input
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.add(new JLabel("Kode Barang:"));
        txtKodeBarang = new JTextField(15);
        txtKodeBarang.addActionListener(e -> addProduct());
        topPanel.add(txtKodeBarang);
        JButton btnAdd = new JButton("Tambah");
        btnAdd.addActionListener(e -> addProduct());
        topPanel.add(btnAdd);
        add(topPanel, BorderLayout.NORTH);
        
        // Center - Cart Table
        String[] columns = {"Kode", "Nama Produk", "Harga", "Qty", "Subtotal"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 3; // Only qty editable
            }
        };
        tableCart = new JTable(tableModel);
        tableCart.getModel().addTableModelListener(e -> {
            if (e.getColumn() == 3) updateQty(e.getFirstRow());
        });
        add(new JScrollPane(tableCart), BorderLayout.CENTER);
        
        // Right - Summary
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.setBorder(BorderFactory.createTitledBorder("Pembayaran"));
        rightPanel.setPreferredSize(new Dimension(250, 0));
        
        lblTotal = new JLabel("Total: Rp 0");
        lblTotal.setFont(new Font("Arial", Font.BOLD, 20));
        lblTotal.setAlignmentX(Component.CENTER_ALIGNMENT);
        rightPanel.add(Box.createVerticalStrut(20));
        rightPanel.add(lblTotal);
        
        rightPanel.add(Box.createVerticalStrut(20));
        JPanel payPanel = new JPanel(new FlowLayout());
        payPanel.add(new JLabel("Bayar: Rp"));
        txtBayar = new JTextField(10);
        txtBayar.addActionListener(e -> calculateKembalian());
        payPanel.add(txtBayar);
        rightPanel.add(payPanel);
        
        lblKembalian = new JLabel("Kembalian: Rp 0");
        lblKembalian.setFont(new Font("Arial", Font.BOLD, 16));
        lblKembalian.setAlignmentX(Component.CENTER_ALIGNMENT);
        rightPanel.add(Box.createVerticalStrut(10));
        rightPanel.add(lblKembalian);
        
        rightPanel.add(Box.createVerticalStrut(30));
        JButton btnProcess = new JButton("PROSES PEMBAYARAN");
        btnProcess.setFont(new Font("Arial", Font.BOLD, 14));
        btnProcess.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnProcess.addActionListener(e -> processPayment());
        rightPanel.add(btnProcess);
        
        rightPanel.add(Box.createVerticalStrut(10));
        JButton btnClear = new JButton("Batal / Hapus Semua");
        btnClear.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnClear.addActionListener(e -> clearCart());
        rightPanel.add(btnClear);
        
        add(rightPanel, BorderLayout.EAST);
    }
    
    private void addProduct() {
        String kode = txtKodeBarang.getText().trim();
        if (kode.isEmpty()) return;
        
        try {
            Produk produk = produkDAO.findByKode(kode);
            if (produk == null) {
                JOptionPane.showMessageDialog(this, "Produk tidak ditemukan!");
                return;
            }
            if (produk.getStok() <= 0) {
                JOptionPane.showMessageDialog(this, "Stok produk habis!");
                return;
            }
            
            // Check if already in cart
            for (int i = 0; i < tableModel.getRowCount(); i++) {
                if (tableModel.getValueAt(i, 0).equals(kode)) {
                    int currentQty = (int) tableModel.getValueAt(i, 3);
                    if (currentQty + 1 > produk.getStok()) {
                        JOptionPane.showMessageDialog(this, "Stok tidak mencukupi!");
                        return;
                    }
                    tableModel.setValueAt(currentQty + 1, i, 3);
                    txtKodeBarang.setText("");
                    txtKodeBarang.requestFocus();
                    return;
                }
            }
            
            // Add new row
            DetailPenjualan detail = new DetailPenjualan(
                produk.getIdProduk(), produk.getKodeBarang(), produk.getNamaProduk(),
                1, produk.getHargaJual()
            );
            currentPenjualan.addDetail(detail);
            
            tableModel.addRow(new Object[]{
                produk.getKodeBarang(),
                produk.getNamaProduk(),
                currencyFormat.format(produk.getHargaJual()),
                1,
                currencyFormat.format(produk.getHargaJual())
            });
            
            updateTotal();
            txtKodeBarang.setText("");
            txtKodeBarang.requestFocus();
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }
    
    private void updateQty(int row) {
        try {
            int newQty = Integer.parseInt(tableModel.getValueAt(row, 3).toString());
            if (newQty <= 0) {
                tableModel.removeRow(row);
                currentPenjualan.getDetails().remove(row);
            } else {
                DetailPenjualan detail = currentPenjualan.getDetails().get(row);
                detail.setQty(newQty);
                tableModel.setValueAt(currencyFormat.format(detail.getSubtotal()), row, 4);
            }
            updateTotal();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Qty harus angka!");
        }
    }
    
    private void updateTotal() {
        BigDecimal total = BigDecimal.ZERO;
        for (DetailPenjualan d : currentPenjualan.getDetails()) {
            total = total.add(d.getSubtotal());
        }
        currentPenjualan.setTotalHarga(total);
        lblTotal.setText("Total: " + currencyFormat.format(total));
    }
    
    private void calculateKembalian() {
        try {
            BigDecimal bayar = new BigDecimal(txtBayar.getText().trim());
            BigDecimal kembalian = bayar.subtract(currentPenjualan.getTotalHarga());
            lblKembalian.setText("Kembalian: " + currencyFormat.format(kembalian));
            currentPenjualan.setBayar(bayar);
            currentPenjualan.setKembalian(kembalian);
        } catch (NumberFormatException e) {
            lblKembalian.setText("Kembalian: -");
        }
    }
    
    private void processPayment() {
        if (currentPenjualan.getDetails().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Keranjang kosong!");
            return;
        }
        
        calculateKembalian();
        
        if (currentPenjualan.getBayar().compareTo(currentPenjualan.getTotalHarga()) < 0) {
            JOptionPane.showMessageDialog(this, "Pembayaran kurang!");
            return;
        }
        
        try {
            int idPenjualan = penjualanDAO.createPenjualan(currentPenjualan);
            JOptionPane.showMessageDialog(this, 
                "Transaksi berhasil!\nNo. Transaksi: " + idPenjualan + 
                "\nTotal: " + currencyFormat.format(currentPenjualan.getTotalHarga()) +
                "\nBayar: " + currencyFormat.format(currentPenjualan.getBayar()) +
                "\nKembalian: " + currencyFormat.format(currentPenjualan.getKembalian())
            );
            clearCart();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private void clearCart() {
        tableModel.setRowCount(0);
        currentPenjualan = new Penjualan();
        currentPenjualan.setIdKasir(kasir.getIdKasir());
        lblTotal.setText("Total: Rp 0");
        lblKembalian.setText("Kembalian: Rp 0");
        txtBayar.setText("");
        txtKodeBarang.setText("");
        txtKodeBarang.requestFocus();
    }
}
