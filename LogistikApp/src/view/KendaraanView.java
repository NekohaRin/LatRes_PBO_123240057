package view;

import controller.KendaraanController;
import model.Kendaraan;

import javax.swing.*;
import javax.swing.table.DefaultTableModel; 
import java.awt.*;
import java.util.List;

public class KendaraanView extends JFrame {

    private String username;                 
    private KendaraanController controller;  
    private JTable table;                    
    private DefaultTableModel tableModel;   
    private JTextField txtCari;              

    public KendaraanView(String username) {
        this.username = username;
        this.controller = new KendaraanController();
        initComponents();
        loadData(); 
    }

    private void initComponents() {
        setTitle("Kelola Data Kendaraan");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(650, 480);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        mainPanel.setBackground(Color.WHITE);

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(Color.WHITE);

        JLabel lblTitle = new JLabel("Tabel Data Kendaraan");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));
        lblTitle.setForeground(new Color(30, 80, 160));
        topPanel.add(lblTitle, BorderLayout.WEST);

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 0));
        searchPanel.setBackground(Color.WHITE);
        txtCari = new JTextField(15);
        JButton btnCari = new JButton("Cari Data");
        btnCari.setBackground(new Color(30, 80, 160));
        btnCari.setForeground(Color.WHITE);
        btnCari.setFocusPainted(false);
        searchPanel.add(new JLabel("Cari:"));
        searchPanel.add(txtCari);
        searchPanel.add(btnCari);
        topPanel.add(searchPanel, BorderLayout.EAST);

        mainPanel.add(topPanel, BorderLayout.NORTH);
        String[] kolom = {"ID", "Plat Nomor", "Jenis", "Merk"};
        tableModel = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int r, int c) { return false; }
        };

        table = new JTable(tableModel); 
        table.setFont(new Font("Arial", Font.PLAIN, 12));
        table.setRowHeight(24); 
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        mainPanel.add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        bottomPanel.setBackground(Color.WHITE);

        JButton btnTambah  = buatTombol("Tambah",          new Color(34, 139, 34));  // Hijau
        JButton btnEdit    = buatTombol("Edit",            new Color(200, 140, 0));  // Kuning-oranye
        JButton btnHapus   = buatTombol("Hapus",           new Color(180, 50, 50));  // Merah
        JButton btnKembali = buatTombol("Kembali ke Menu", new Color(80, 80, 80));   // Abu-abu

        bottomPanel.add(btnTambah);
        bottomPanel.add(btnEdit);
        bottomPanel.add(btnHapus);
        bottomPanel.add(btnKembali);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);

        btnCari.addActionListener(e -> doSearch());
        txtCari.addActionListener(e -> doSearch());

        btnTambah.addActionListener(e -> showFormDialog(null));

        btnEdit.addActionListener(e -> {
            int row = table.getSelectedRow(); 
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Pilih data yang ingin diedit!",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int id    = (int)    tableModel.getValueAt(row, 0); 
            String plat  = (String) tableModel.getValueAt(row, 1); 
            String jenis = (String) tableModel.getValueAt(row, 2); 
            String merk  = (String) tableModel.getValueAt(row, 3); 

            showFormDialog(new Kendaraan(id, plat, jenis, merk));
        });

        btnHapus.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Pilih data yang ingin dihapus!",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int id = (int) tableModel.getValueAt(row, 0);
            int confirm = JOptionPane.showConfirmDialog(this,
                "Yakin hapus data ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                if (controller.hapusKendaraan(id)) {
                    JOptionPane.showMessageDialog(this, "Data berhasil dihapus!");
                    loadData();
                }
            }
        });

        btnKembali.addActionListener(e -> {
            dispose();
            new MenuView(username);
        });

        setVisible(true);
    }

    private void showFormDialog(Kendaraan kendaraan) {
        boolean isEdit = (kendaraan != null); 
        JDialog dialog = new JDialog(this, isEdit ? "Edit Kendaraan" : "Tambah Kendaraan", true);
        dialog.setSize(350, 250);
        dialog.setLocationRelativeTo(this);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        JTextField txtPlat = new JTextField(isEdit ? kendaraan.getPlatNomor() : "", 18);
        String[] jenisOptions = {"Truk", "Pickup", "Van"};
        JComboBox<String> cbJenis = new JComboBox<>(jenisOptions);
        if (isEdit) cbJenis.setSelectedItem(kendaraan.getJenis()); 
        JTextField txtMerk = new JTextField(isEdit ? kendaraan.getMerk() : "", 18);
        gbc.gridx = 0; gbc.gridy = 0; panel.add(new JLabel("Plat Nomor:"), gbc);
        gbc.gridx = 1; panel.add(txtPlat, gbc);
        gbc.gridx = 0; gbc.gridy = 1; panel.add(new JLabel("Jenis:"), gbc);
        gbc.gridx = 1; panel.add(cbJenis, gbc);
        gbc.gridx = 0; gbc.gridy = 2; panel.add(new JLabel("Merk:"), gbc);
        gbc.gridx = 1; panel.add(txtMerk, gbc);

        JButton btnSimpan = new JButton("Simpan");
        btnSimpan.setBackground(new Color(30, 80, 160));
        btnSimpan.setForeground(Color.WHITE);
        btnSimpan.setFocusPainted(false);
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        panel.add(btnSimpan, gbc);

        btnSimpan.addActionListener(e -> {
            String plat  = txtPlat.getText().trim();
            String jenis = (String) cbJenis.getSelectedItem();
            String merk  = txtMerk.getText().trim();

            if (plat.isEmpty() || merk.isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Semua field harus diisi!",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
                return;
            }

            boolean berhasil;
            if (isEdit) {
                berhasil = controller.editKendaraan(kendaraan.getId(), plat, jenis, merk);
            } else {
                berhasil = controller.tambahKendaraan(plat, jenis, merk);
            }

            if (berhasil) {
                JOptionPane.showMessageDialog(dialog, "Data berhasil disimpan!");
                dialog.dispose(); 
                loadData();       
                JOptionPane.showMessageDialog(dialog, "Gagal menyimpan data!",
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        dialog.add(panel);
        dialog.setVisible(true);
    }

    private void doSearch() {
        String keyword = txtCari.getText().trim();
        List<Kendaraan> list = keyword.isEmpty()
            ? controller.getAllKendaraan()          
            : controller.searchKendaraan(keyword);  
    }

    private void loadData() {
        tampilkanData(controller.getAllKendaraan());
    }

    private void tampilkanData(List<Kendaraan> list) {
        tableModel.setRowCount(0); 
        for (Kendaraan k : list) {
            tableModel.addRow(new Object[]{k.getId(), k.getPlatNomor(), k.getJenis(), k.getMerk()});
        }
    }

    private JButton buatTombol(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Arial", Font.BOLD, 12));
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }
}