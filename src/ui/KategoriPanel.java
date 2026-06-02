// src/ui/KategoriPanel.java
package ui;

import dao.KategoriDAO;
import model.Kategori;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class KategoriPanel extends JPanel {
    private JTextField txtNama, txtDeskripsi;
    private JTable table;
    private DefaultTableModel tableModel;
    private KategoriDAO kategoriDAO = new KategoriDAO();
    private int selectedId = -1;
    
    public KategoriPanel() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Form
        JPanel formPanel = new JPanel(new GridLayout(3, 2, 5, 5));
        formPanel.setBorder(BorderFactory.createTitledBorder("Form Kategori"));
        
        formPanel.add(new JLabel("Nama Kategori:"));
        txtNama = new JTextField();
        formPanel.add(txtNama);
        
        formPanel.add(new JLabel("Deskripsi:"));
        txtDeskripsi = new JTextField();
        formPanel.add(txtDeskripsi);
        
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
        String[] columns = {"ID", "Nama Kategori", "Deskripsi"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        table.getSelectionModel().addListSelectionListener(e -> selectRow());
        add(new JScrollPane(table), BorderLayout.CENTER);
        
        loadData();
    }
    
    private void loadData() {
        tableModel.setRowCount(0);
        try {
            List<Kategori> list = kategoriDAO.findAll();
            for (Kategori k : list) {
                tableModel.addRow(new Object[]{k.getIdKategori(), k.getNamaKategori(), k.getDeskripsi()});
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
            txtDeskripsi.setText((String) tableModel.getValueAt(row, 2));
        }
    }
    
    private void save() {
        try {
            Kategori k = new Kategori();
            k.setNamaKategori(txtNama.getText().trim());
            k.setDeskripsi(txtDeskripsi.getText().trim());
            kategoriDAO.insert(k);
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
            Kategori k = new Kategori();
            k.setIdKategori(selectedId);
            k.setNamaKategori(txtNama.getText().trim());
            k.setDeskripsi(txtDeskripsi.getText().trim());
            kategoriDAO.update(k);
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
                kategoriDAO.delete(selectedId);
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
        txtDeskripsi.setText("");
        table.clearSelection();
    }
}
