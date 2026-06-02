// src/ui/MainFrame.java
package ui;

import model.Kasir;
import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    private Kasir currentKasir;
    private JTabbedPane tabbedPane;
    
    public MainFrame(Kasir kasir) {
        this.currentKasir = kasir;
        
        setTitle("POS Minimarket - " + kasir.getNamaKasir() + " (" + kasir.getRole() + ")");
        setSize(1100, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Menu Bar
        JMenuBar menuBar = new JMenuBar();
        JMenu menuFile = new JMenu("File");
        JMenuItem menuLogout = new JMenuItem("Logout");
        menuLogout.addActionListener(e -> logout());
        JMenuItem menuExit = new JMenuItem("Exit");
        menuExit.addActionListener(e -> System.exit(0));
        menuFile.add(menuLogout);
        menuFile.addSeparator();
        menuFile.add(menuExit);
        menuBar.add(menuFile);
        setJMenuBar(menuBar);
        
        // Tabs
        tabbedPane = new JTabbedPane();
        tabbedPane.addTab("POS Kasir", new POSPanel(currentKasir));
        tabbedPane.addTab("Penerimaan Barang", new PenerimaanPanel(currentKasir));
        tabbedPane.addTab("Log Stok Gudang", new StokLogPanel());
        
        if ("admin".equals(kasir.getRole())) {
            tabbedPane.addTab("Master Kategori", new KategoriPanel());
            tabbedPane.addTab("Master Supplier", new SupplierPanel());
        }
        
        add(tabbedPane);
    }
    
    private void logout() {
        dispose();
        new LoginFrame().setVisible(true);
    }
}
