package view; 

import controller.AuthController; 
import model.User;                

import javax.swing.*;  
import java.awt.*;     
public class LoginView extends JFrame { 

    private JTextField txtUsername;    
    private JPasswordField txtPassword; 
    private JButton btnLogin;
    private AuthController authController; 

    public LoginView() {
        authController = new AuthController(); 
        initComponents(); 
    }

    private void initComponents() {
        setTitle("LogistikApp - Login");          
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
        setSize(400, 280);                         
        setLocationRelativeTo(null);               
        setResizable(false);                       

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(new Color(245, 245, 250)); 
        GridBagConstraints gbc = new GridBagConstraints(); 
        gbc.insets = new Insets(8, 15, 8, 15); 
        gbc.fill = GridBagConstraints.HORIZONTAL; 

        JLabel lblTitle = new JLabel("Login Sistem", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitle.setForeground(new Color(30, 80, 160));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2; 
        mainPanel.add(lblTitle, gbc);

        JLabel lblUser = new JLabel("Username:");
        lblUser.setFont(new Font("Arial", Font.PLAIN, 13));
        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 2;
        mainPanel.add(lblUser, gbc);

        txtUsername = new JTextField(20);
        txtUsername.setFont(new Font("Arial", Font.PLAIN, 13));
        gbc.gridy = 2;
        mainPanel.add(txtUsername, gbc);

        JLabel lblPass = new JLabel("Password:");
        lblPass.setFont(new Font("Arial", Font.PLAIN, 13));
        gbc.gridy = 3;
        mainPanel.add(lblPass, gbc);

        txtPassword = new JPasswordField(20);
        txtPassword.setFont(new Font("Arial", Font.PLAIN, 13));
        gbc.gridy = 4;
        mainPanel.add(txtPassword, gbc);

        btnLogin = new JButton("Login");
        btnLogin.setFont(new Font("Arial", Font.BOLD, 13));
        btnLogin.setBackground(new Color(30, 80, 160));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFocusPainted(false);
        btnLogin.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)); 
        gbc.gridy = 5;
        mainPanel.add(btnLogin, gbc);

        btnLogin.addActionListener(e -> doLogin());

        txtPassword.addActionListener(e -> doLogin());

        add(mainPanel); 
        setVisible(true); 
    }

    private void doLogin() {
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword()).trim();

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Username dan password tidak boleh kosong!",
                "Peringatan",
                JOptionPane.WARNING_MESSAGE); 
            return;
        }

        User user = authController.login(username, password);

        if (user != null) {
            JOptionPane.showMessageDialog(this,
                "Login berhasil! Selamat datang, " + user.getUsername(),
                "Sukses",
                JOptionPane.INFORMATION_MESSAGE);

            dispose(); 

            new MenuView(user.getUsername());
        } else {
            JOptionPane.showMessageDialog(this,
                "Username atau password salah!",
                "Login Gagal",
                JOptionPane.ERROR_MESSAGE); 
            txtPassword.setText(""); 
        }
    }
}