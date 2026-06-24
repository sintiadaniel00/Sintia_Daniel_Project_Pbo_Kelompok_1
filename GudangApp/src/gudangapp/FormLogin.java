/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gudangapp;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FormLogin extends JFrame {

    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin, btnCancel;

    public FormLogin() {
        // Konfigurasi Window Login
        setTitle("Login Multi-User Sistem Gudang");
        setSize(350, 220);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); 
        setLayout(new BorderLayout(10, 10));

        // 1. Bagian Atas: Judul
        JLabel lblJudul = new JLabel("LOGIN MULTI-USER", JLabel.CENTER);
        lblJudul.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblJudul.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
        add(lblJudul, BorderLayout.NORTH);

        // 2. Bagian Tengah: Form Input (Username & Password)
        JPanel pnlInput = new JPanel(new GridLayout(2, 2, 5, 10));
        pnlInput.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        pnlInput.add(new JLabel("Username:"));
        txtUsername = new JTextField();
        pnlInput.add(txtUsername);

        pnlInput.add(new JLabel("Password:"));
        txtPassword = new JPasswordField();
        pnlInput.add(txtPassword);

        add(pnlInput, BorderLayout.CENTER);

        // 3. Bagian Bawah: Tombol Aksi
        JPanel pnlTombol = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        btnLogin = new JButton("Login");
        btnCancel = new JButton("Cancel");
        pnlTombol.add(btnLogin);
        pnlTombol.add(btnCancel);
        add(pnlTombol, BorderLayout.SOUTH);

        // --- LOGIKA TOMBOL DENGAN PERBEDAAN HAK AKSES ---
        btnLogin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = txtUsername.getText();
                String password = new String(txtPassword.getPassword());

                // 1. Jika yang login adalah ADMIN
                if (username.equals("admin") && password.equals("123")) {
                    JOptionPane.showMessageDialog(FormLogin.this, "Login Berhasil sebagai ADMIN!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
                    
                    // Membuka form utama entri barang masuk untuk Admin
                    new AplikasiGudang().setVisible(true);
                    dispose(); 
                } 
                // 2. Jika yang login adalah SUPPLIER
                else if (username.equals("supplier") && password.equals("123")) {
                    JOptionPane.showMessageDialog(FormLogin.this, "Login Berhasil sebagai SUPPLIER!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
                    
                    // Langsung membuka form khusus Supplier secara mandiri
                    new FormSupplier().setVisible(true);
                    dispose(); 
                } 
                // 3. Jika input salah
                else {
                    JOptionPane.showMessageDialog(FormLogin.this, "Username atau Password Salah!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        btnCancel.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0); 
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new FormLogin().setVisible(true);
            }
        });
    }
}

