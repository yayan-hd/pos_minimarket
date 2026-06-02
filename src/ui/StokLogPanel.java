// src/ui/StokLogPanel.java
package ui;

import dao.StokLogDAO;
import model.StokLog;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class StokLogPanel extends JPanel {
    private JTable tableLog;
    private DefaultTableModel tableModel;
    private StokLogDAO stokLogDAO = new StokLogDAO();
    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    
    public StokLogPanel() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Top - Refresh
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnRefresh = new JButton("Refresh");
        btnRefresh.addActionListener(e -> loadData());
        topPanel.add(btnRefresh);
        add(topPanel, BorderLayout.NORTH);
        
        // Table
        String[] columns = {"Tanggal", "Kode", "Nama Produk", "Jenis", 
                           "Sebelum", "Perubahan", "Sesudah", "Referensi", "Kasir", "Keterangan"};
        tableModel = new DefaultTableModel(columns, 0);
        tableLog = new JTable(tableModel);
        tableLog.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        tableLog.getColumnModel().getColumn(0).setPreferredWidth(120);
        tableLog.getColumnModel().getColumn(1).setPreferredWidth(80);
        tableLog.getColumnModel().getColumn(2).setPreferredWidth(150);
        tableLog.getColumnModel().getColumn(9).setPreferredWidth(200);
        add(new JScrollPane(tableLog), BorderLayout.CENTER);
        
        loadData();
    }
    
    private void loadData() {
        tableModel.setRowCount(0);
        try {
            List<StokLog> logs = stokLogDAO.findAll();
            for (StokLog log : logs) {
                tableModel.addRow(new Object[]{
                    log.getTanggal().format(formatter),
                    log.getKodeBarang(),
                    log.getNamaProduk(),
                    log.getJenisMutasi().toUpperCase(),
                    log.getQtySebelum(),
                    (log.getJenisMutasi().equals("masuk") ? "+" : "-") + log.getQtyPerubahan(),
                    log.getQtySesudah(),
                    log.getSumberReferensi(),
                    log.getNamaKasir(),
                    log.getKeterangan()
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }
}
