package view;

import controller.SopirController;
import model.Sopir;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class SopirView extends JFrame {

    private String username;
    private SopirController controller;
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField txtCari;

    public SopirView(String username) {
        this.username = username;
        this.controller = new SopirController();
        initComponents();
        loadData(); 
    }

    private void initComponents() {
        setTitle("Kelola Data Sopir");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(650, 480);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        mainPanel.setBackground(Color.WHITE);

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(Color.WHITE);

        JLabel lblTitle = new JLabel("Tabel Data Sopir");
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

        String[] kolom = {"ID", "Nama Sopir", "No SIM", "No HP"};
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

        JButton btnTambah  = buatTombol("Tambah",          new Color(34, 139, 34));
        JButton btnEdit    = buatTombol("Edit",            new Color(200, 140, 0));
        JButton btnHapus   = buatTombol("Hapus",           new Color(180, 50, 50));
        JButton btnKembali = buatTombol("Kembali ke Menu", new Color(80, 80, 80));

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
            int id      = (int)    tableModel.getValueAt(row, 0);
            String nama  = (String) tableModel.getValueAt(row, 1);
            String noSim = (String) tableModel.getValueAt(row, 2);
            String noHp  = (String) tableModel.getValueAt(row, 3);
            showFormDialog(new Sopir(id, nama, noSim, noHp));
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
                if (controller.hapusSopir(id)) {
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

    private void showFormDialog(Sopir sopir) {
        boolean isEdit = (sopir != null);
        JDialog dialog = new JDialog(this, isEdit ? "Edit Sopir" : "Tambah Sopir", true);
        dialog.setSize(350, 250);
        dialog.setLocationRelativeTo(this);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JTextField txtNama  = new JTextField(isEdit ? sopir.getNama()  : "", 18);
        JTextField txtNoSim = new JTextField(isEdit ? sopir.getNoSim() : "", 18);
        JTextField txtNoHp  = new JTextField(isEdit ? sopir.getNoHp()  : "", 18);

        gbc.gridx = 0; gbc.gridy = 0; panel.add(new JLabel("Nama Sopir:"), gbc);
        gbc.gridx = 1; panel.add(txtNama, gbc);
        gbc.gridx = 0; gbc.gridy = 1; panel.add(new JLabel("No SIM:"), gbc);
        gbc.gridx = 1; panel.add(txtNoSim, gbc);
        gbc.gridx = 0; gbc.gridy = 2; panel.add(new JLabel("No HP:"), gbc);
        gbc.gridx = 1; panel.add(txtNoHp, gbc);

        JButton btnSimpan = new JButton("Simpan");
        btnSimpan.setBackground(new Color(30, 80, 160));
        btnSimpan.setForeground(Color.WHITE);
        btnSimpan.setFocusPainted(false);
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        panel.add(btnSimpan, gbc);

        btnSimpan.addActionListener(e -> {
            String nama  = txtNama.getText().trim();
            String noSim = txtNoSim.getText().trim();
            String noHp  = txtNoHp.getText().trim();

            if (nama.isEmpty() || noSim.isEmpty() || noHp.isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Semua field harus diisi!",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
                return;
            }

            boolean berhasil;
            if (isEdit) {
                berhasil = controller.editSopir(sopir.getId(), nama, noSim, noHp);
            } else {
                berhasil = controller.tambahSopir(nama, noSim, noHp);
            }

            if (berhasil) {
                JOptionPane.showMessageDialog(dialog, "Data berhasil disimpan!");
                dialog.dispose();
                loadData(); 
            } else {
                JOptionPane.showMessageDialog(dialog, "Gagal menyimpan data!",
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        dialog.add(panel);
        dialog.setVisible(true);
    }

    private void doSearch() {
        String keyword = txtCari.getText().trim();
        List<Sopir> list = keyword.isEmpty()
            ? controller.getAllSopir()
            : controller.searchSopir(keyword);
        tampilkanData(list);
    }

    private void loadData() {
        tampilkanData(controller.getAllSopir());
    }

    private void tampilkanData(List<Sopir> list) {
        tableModel.setRowCount(0);
        for (Sopir s : list) {
            tableModel.addRow(new Object[]{s.getId(), s.getNama(), s.getNoSim(), s.getNoHp()});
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