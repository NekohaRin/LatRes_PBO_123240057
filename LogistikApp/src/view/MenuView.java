package view;

import javax.swing.*;
import java.awt.*;


public class MenuView extends JFrame {

    private String username;

    public MenuView(String username) {
        this.username = username;
        initComponents();
    }

    private void initComponents() {
        setTitle("LogistikApp - Menu Utama");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(350, 300);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(new Color(245, 245, 250));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 30, 10, 30);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblWelcome = new JLabel("Selamat Datang, " + username + "!", SwingConstants.CENTER);
        lblWelcome.setFont(new Font("Arial", Font.BOLD, 18));
        lblWelcome.setForeground(new Color(30, 80, 160));
        gbc.gridx = 0; gbc.gridy = 0;
        mainPanel.add(lblWelcome, gbc);

        JLabel lblSub = new JLabel("Pilih menu kelola data:", SwingConstants.CENTER);
        lblSub.setFont(new Font("Arial", Font.PLAIN, 12));
        gbc.gridy = 1;
        mainPanel.add(lblSub, gbc);

        JButton btnKendaraan = buatTombol("Data Kendaraan");
        gbc.gridy = 2;
        mainPanel.add(btnKendaraan, gbc);

        JButton btnSopir = buatTombol("Data Sopir");
        gbc.gridy = 3;
        mainPanel.add(btnSopir, gbc);

        JButton btnLogout = buatTombol("Logout");
        btnLogout.setBackground(new Color(180, 50, 50));
        gbc.gridy = 4;
        mainPanel.add(btnLogout, gbc);

        btnKendaraan.addActionListener(e -> {
            dispose();
            new KendaraanView(username);
        });

        btnSopir.addActionListener(e -> {
            dispose();
            new SopirView(username);
        });

        btnLogout.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this,
                "Yakin ingin logout?", "Konfirmasi",
                JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                dispose();
                new LoginView();
            }
        });

        add(mainPanel);
        setVisible(true);
    }

    private JButton buatTombol(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Arial", Font.BOLD, 13));
        btn.setBackground(new Color(30, 80, 160));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(220, 38)); 
        return btn;
    }
}