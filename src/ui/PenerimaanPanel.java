// src/ui/PenerimaanPanel.java
package ui;

import dao.PembelianDAO;
import dao.ProdukDAO;
import dao.SupplierDAO;
import model.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class PenerimaanPanel extends JPanel {
    private Kasir kasir;
    private JComboBox<Supplier> cmbSupplier;
    private JTextField txtKodeBarang, txtQty, txtHargaBeli;
    private JTable tableItems;
    private DefaultTableModel tableModel;
    private JLabel lblTotal;
    private ProdukDAO produkDAO = new ProdukDAO();
    private SupplierDAO supplierDAO = new SupplierDAO();
    private PembelianDAO pembelianDAO = new PembelianDAO();
    private Pembelian currentPembelian;
    private NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
    
    public PenerimaanPanel(Kasir kasir) {
        this.kasir = kasir;
        this.currentPembelian = new Pembelian();
        currentPembelian.setIdKasir(kasir.getIdKasir());
        
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Top - Supplier & Input
        JPanel topPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        
        JPanel supplierPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        supplierPanel.add(new JLabel("Supplier:"));
        cmbSupplier = new JComboBox<>();
        loadSuppliers();
        supplierPanel.add(cmbSupplier);
        topPanel.add(supplierPanel);
        
        JPanel inputPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        inputPanel.add(new JLabel("Kode Barang:"));
        txtKodeBarang = new JTextField(12);
        inputPanel.add(txtKodeBarang);
        inputPanel.add(new JLabel("Qty:"));
        txtQty = new JTextField(5);
        inputPanel.add(txtQty);
        inputPanel.add(new JLabel("Harga Beli:"));
        txtHargaBeli = new JTextField(10);
        inputPanel.add(txtHargaBeli);
        JButton btnAdd = new JButton("Tambah");
        btnAdd.addActionListener(e -> addItem());
        inputPanel.add(btnAdd);
        topPanel.add(inputPanel);
        
        add(topPanel, BorderLayout.NORTH);
        
        // Center - Table
        String[] columns = {"Kode", "Nama Produk", "Qty", "Harga Beli", "Subtotal"};
        tableModel = new DefaultTableModel(columns, 0);
        tableItems = new JTable(tableModel);
        add(new JScrollPane(tableItems), BorderLayout.CENTER);
        
        // Bottom - Total & Process
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        lblTotal = new JLabel("Total: Rp 0");
        lblTotal.setFont(new Font("Arial", Font.BOLD, 16));
        bottomPanel.add(lblTotal);
        bottomPanel.add(Box.createHorizontalStrut(20));
        JButton btnProcess = new JButton("PROSES PENERIMAAN");
        btnProcess.addActionListener(e -> processReceiving());
        bottomPanel.add(btnProcess);
        JButton btnClear = new JButton("Batal");
        btnClear.addActionListener(e -> clearItems());
        bottomPanel.add(btnClear);
        add(bottomPanel, BorderLayout.SOUTH);
    }
    
    private void loadSuppliers() {
        try {
            List<Supplier> suppliers = supplierDAO.findAll();
            for (Supplier s : suppliers) {
                cmbSupplier.addItem(s);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    private void addItem() {
        try {
            String kode = txtKodeBarang.getText().trim();
            int qty = Integer.parseInt(txtQty.getText().trim());
            BigDecimal harga = new BigDecimal(txtHargaBeli.getText().trim());
            
            Produk produk = produkDAO.findByKode(kode);
            if (produk == null) {
                JOptionPane.showMessageDialog(this, "Produk tidak ditemukan!");
                return;
            }
            
            DetailPembelian detail = new DetailPembelian(
                produk.getIdProduk(), produk.getKodeBarang(), produk.getNamaProduk(),
                qty, harga
            );
            currentPembelian.addDetail(detail);
            
            tableModel.addRow(new Object[]{
                produk.getKodeBarang(),
                produk.getNamaProduk(),
                qty,
                currencyFormat.format(harga),
                currencyFormat.format(detail.getSubtotal())
            });
            
            updateTotal();
            clearInputs();
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Qty dan Harga harus angka!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }
    
    private void updateTotal() {
        BigDecimal total = BigDecimal.ZERO;
        for (DetailPembelian d : currentPembelian.getDetails()) {
            total = total.add(d.getSubtotal());
        }
        currentPembelian.setTotal(total);
        lblTotal.setText("Total: " + currencyFormat.format(total));
    }
    
    private void processReceiving() {
        if (currentPembelian.getDetails().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Tidak ada item!");
            return;
        }
        if (cmbSupplier.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Pilih supplier!");
            return;
        }
        
        try {
            Supplier supplier = (Supplier) cmbSupplier.getSelectedItem();
            currentPembelian.setIdSupplier(supplier.getIdSupplier());
            
            int idPembelian = pembelianDAO.createPembelian(currentPembelian);
            JOptionPane.showMessageDialog(this, 
                "Penerimaan berhasil!\nNo. Penerimaan: " + idPembelian);
            clearItems();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private void clearInputs() {
        txtKodeBarang.setText("");
        txtQty.setText("");
        txtHargaBeli.setText("");
        txtKodeBarang.requestFocus();
    }
    
    private void clearItems() {
        tableModel.setRowCount(0);
        currentPembelian = new Pembelian();
        currentPembelian.setIdKasir(kasir.getIdKasir());
        lblTotal.setText("Total: Rp 0");
        clearInputs();
    }
}
