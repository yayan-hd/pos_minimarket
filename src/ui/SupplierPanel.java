// src/ui/SupplierPanel.java
package ui;

import dao.SupplierDAO;
import model.Supplier;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class SupplierPanel extends JPanel {
    private JTextField txtNama, txtKontak, txtTelepon, txtAlamat, txtEmail;
    private JTable table;
    private DefaultTableModel tableModel;
    private SupplierDAO supplierDAO = new SupplierDAO();
    private int selectedId = -1;
    
    public SupplierPanel() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Form
        JPanel formPanel = new JPanel(new GridLayout(6, 2, 5, 5));
        formPanel.setBorder(BorderFactory.createTitledBorder("Form Supplier"));
        
        formPanel.add(new JLabel("Nama Supplier:"));
        txtNama = new JTextField();
        formPanel.add(txtNama);
        
        formPanel.add(new JLabel("Kontak Person:"));
        txtKontak = new JTextField();
        formPanel.add(txtKontak);
        
        formPanel.add(new JLabel("Telepon:"));
        txtTelepon = new JTextField();
        formPanel.add(txtTelepon);
        
        formPanel.add(new JLabel("Alamat:"));
        txtAlamat = new JTextField();
        formPanel.add(txtAlamat);
        
        formPanel.add(new JLabel("Email:"));
        txtEmail = new JTextField();
        formPanel.add(txtEmail);
        
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnSave = new JButton("Simpan");
        btnSave.addActionListener(e -> save());
        JButton btnUpdate = new JButton("Update");
        btnUpdate.addActionListener(e -> update());
        JButton btnDelete = new JButton("Hapus");
        btnDelete.addActionListener(e -> delete());
        JButton btnClear = new JButton("Clear");
        btnClear.addActionListener(e -> clearForm());
        btnPanel.add(btnSave);
        btnPanel.add(btnUpdate);
        btnPanel.add(btnDelete);
        btnPanel.add(btnClear);
        formPanel.add(new JLabel());
        formPanel.add(btnPanel);
        
        add(formPanel, BorderLayout.NORTH);
        
        // Table
        String[] columns = {"ID", "Nama Supplier", "Kontak", "Telepon", "Alamat", "Email"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        table.getSelectionModel().addListSelectionListener(e -> selectRow());
        add(new JScrollPane(table), BorderLayout.CENTER);
        
        loadData();
    }
    
    private void loadData() {
        tableModel.setRowCount(0);
        try {
            List<Supplier> list = supplierDAO.findAll();
            for (Supplier s : list) {
                tableModel.addRow(new Object[]{
                    s.getIdSupplier(), s.getNamaSupplier(), s.getKontakPerson(),
                    s.getTelepon(), s.getAlamat(), s.getEmail()
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }
    
    private void selectRow() {
        int row = table.getSelectedRow();
        if (row >= 0) {
            selectedId = (int) tableModel.getValueAt(row, 0);
            txtNama.setText((String) tableModel.getValueAt(row, 1));
            txtKontak.setText((String) tableModel.getValueAt(row, 2));
            txtTelepon.setText((String) tableModel.getValueAt(row, 3));
            txtAlamat.setText((String) tableModel.getValueAt(row, 4));
            txtEmail.setText((String) tableModel.getValueAt(row, 5));
        }
    }
    
    private void save() {
        try {
            Supplier s = new Supplier();
            s.setNamaSupplier(txtNama.getText().trim());
            s.setKontakPerson(txtKontak.getText().trim());
            s.setTelepon(txtTelepon.getText().trim());
            s.setAlamat(txtAlamat.getText().trim());
            s.setEmail(txtEmail.getText().trim());
            supplierDAO.insert(s);
            JOptionPane.showMessageDialog(this, "Berhasil disimpan!");
            loadData();
            clearForm();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }
    
    private void update() {
        if (selectedId < 0) {
            JOptionPane.showMessageDialog(this, "Pilih data terlebih dahulu!");
            return;
        }
        try {
            Supplier s = new Supplier();
            s.setIdSupplier(selectedId);
            s.setNamaSupplier(txtNama.getText().trim());
            s.setKontakPerson(txtKontak.getText().trim());
            s.setTelepon(txtTelepon.getText().trim());
            s.setAlamat(txtAlamat.getText().trim());
            s.setEmail(txtEmail.getText().trim());
            supplierDAO.update(s);
            JOptionPane.showMessageDialog(this, "Berhasil diupdate!");
            loadData();
            clearForm();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }
    
    private void delete() {
        if (selectedId < 0) {
            JOptionPane.showMessageDialog(this, "Pilih data terlebih dahulu!");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this, "Yakin hapus?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                supplierDAO.delete(selectedId);
                JOptionPane.showMessageDialog(this, "Berhasil dihapus!");
                loadData();
                clearForm();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            }
        }
    }
    
    private void clearForm() {
        selectedId = -1;
        txtNama.setText("");
        txtKontak.setText("");
        txtTelepon.setText("");
        txtAlamat.setText("");
        txtEmail.setText("");
        table.clearSelection();
    }
}
