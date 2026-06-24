/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gudangapp;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FormSupplier extends JFrame {

    // Menambahkan variabel input baru untuk Kode dan Nama Barang
    private JTextField txtNamaSupp, txtAsal, txtTujuan, txtKodeBarang, txtNamaBarang, txtQuantity, txtTglKirim;
    private JButton btnSimpan, btnClear, btnKembali;
    private JTable tblSupplier;
    private DefaultTableModel modelTabel;

    public FormSupplier() {
        // Konfigurasi Window Menu Supplier
        setTitle("Menu Manajemen Supplier");
        setSize(850, 560); // Ukuran diperlebar sedikit agar komponen baru muat dengan rapi
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Menutup aplikasi jika jendela utama ini di-close
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // ==================================================
        //       PROSES MEMBUAT MENU BAR EXIT (BARU)
        // ==================================================
        JMenuBar menuBar = new JMenuBar();
        JMenu menuOpsi = new JMenu("Opsi");
        JMenuItem itemLogout = new JMenuItem("Exit / Kembali ke Login");
        
        menuOpsi.add(itemLogout);
        menuBar.add(menuOpsi);
        setJMenuBar(menuBar);
        // ==================================================

        // 1. Bagian Atas: Judul
        JLabel lblJudul = new JLabel("FORM MANAJEMEN PENGIRIMAN SUPPLIER", JLabel.CENTER);
        lblJudul.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblJudul.setBorder(BorderFactory.createEmptyBorder(15, 10, 10, 10));
        add(lblJudul, BorderLayout.NORTH);

        // 2. Bagian Tengah Kiri: Form Input Data Supplier
        JPanel pnlInput = new JPanel(new GridBagLayout());
        pnlInput.setBorder(BorderFactory.createTitledBorder("Input Logistik Supplier"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(6, 10, 6, 10);

        // Input 1: Nama Supplier
        gbc.gridx = 0; gbc.gridy = 0; pnlInput.add(new JLabel("Nama Supplier:"), gbc);
        gbc.gridx = 1; txtNamaSupp = new JTextField(15); pnlInput.add(txtNamaSupp, gbc);

        // Input 2: Asal Barang
        gbc.gridx = 0; gbc.gridy = 1; pnlInput.add(new JLabel("Asal Barang:"), gbc);
        gbc.gridx = 1; txtAsal = new JTextField(15); pnlInput.add(txtAsal, gbc);

        // Input 3: Tujuan
        gbc.gridx = 0; gbc.gridy = 2; pnlInput.add(new JLabel("Tujuan:"), gbc);
        gbc.gridx = 1; txtTujuan = new JTextField(15); pnlInput.add(txtTujuan, gbc);

        // Input 4: Kode / ID Barang (BARU)
        gbc.gridx = 0; gbc.gridy = 3; pnlInput.add(new JLabel("Kode (ID) Barang:"), gbc);
        gbc.gridx = 1; txtKodeBarang = new JTextField(15); pnlInput.add(txtKodeBarang, gbc);

        // Input 5: Nama Barang (BARU)
        gbc.gridx = 0; gbc.gridy = 4; pnlInput.add(new JLabel("Nama Barang:"), gbc);
        gbc.gridx = 1; txtNamaBarang = new JTextField(15); pnlInput.add(txtNamaBarang, gbc);

        // Input 6: Quantity
        gbc.gridx = 0; gbc.gridy = 5; pnlInput.add(new JLabel("Quantity:"), gbc);
        gbc.gridx = 1; txtQuantity = new JTextField(15); pnlInput.add(txtQuantity, gbc);

        // Input 7: Tanggal Pengiriman
        gbc.gridx = 0; gbc.gridy = 6; pnlInput.add(new JLabel("Tgl Pengiriman:"), gbc);
        gbc.gridx = 1; txtTglKirim = new JTextField(15); 
        txtTglKirim.setText("DD-MM-YYYY"); 
        pnlInput.add(txtTglKirim, gbc);

        // Panel Tombol Aksi Form
        JPanel pnlTombolForm = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        btnSimpan = new JButton("Simpan");
        btnClear = new JButton("Clear");
        pnlTombolForm.add(btnSimpan);
        pnlTombolForm.add(btnClear);
        
        JPanel pnlKiriKombinasi = new JPanel(new BorderLayout());
        pnlKiriKombinasi.add(pnlInput, BorderLayout.CENTER);
        pnlKiriKombinasi.add(pnlTombolForm, BorderLayout.SOUTH);
        add(pnlKiriKombinasi, BorderLayout.WEST);

        // 3. Bagian Tengah Kanan: Tabel Log Pengiriman Supplier (Ditambah kolom Kode & Nama Barang)
        String[] kolom = {"Supplier", "Asal", "Tujuan", "Kode Barang", "Nama Barang", "Qty", "Tgl Kirim"};
        modelTabel = new DefaultTableModel(kolom, 0);
        tblSupplier = new JTable(modelTabel);
        JScrollPane scrollTabel = new JScrollPane(tblSupplier);
        scrollTabel.setBorder(BorderFactory.createTitledBorder("Data Log Pengiriman"));
        add(scrollTabel, BorderLayout.CENTER);

        // 4. Bagian Bawah: Tombol Navigasi Kembali Manual
        JPanel pnlBawah = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        btnKembali = new JButton("← Kembali");
        btnKembali.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnKembali.setBackground(new Color(108, 117, 125));
        btnKembali.setForeground(Color.WHITE);
        pnlBawah.add(btnKembali);
        add(pnlBawah, BorderLayout.SOUTH);

        // --- LOGIKA TOMBOL & MENU ---

        // Logika Menu Exit / Kembali ke Login (BARU)
        itemLogout.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Membuka kembali Form Login
                new FormLogin().setVisible(true);
                // Menutup panel supplier saat ini
                dispose();
            }
        });

        // Logika Simpan Data ke Tabel
                btnSimpan.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String namaSupp = txtNamaSupp.getText();
                String asal = txtAsal.getText();
                String tujuan = txtTujuan.getText();
                String kodeBarang = txtKodeBarang.getText();
                String namaBarang = txtNamaBarang.getText();
                String qty = txtQuantity.getText();
                String tglKirim = txtTglKirim.getText();

                if (namaSupp.isEmpty() || asal.isEmpty() || tujuan.isEmpty() || kodeBarang.isEmpty() || namaBarang.isEmpty() || qty.isEmpty() || tglKirim.isEmpty()) {
                    JOptionPane.showMessageDialog(FormSupplier.this, "Semua kolom input wajib diisi!", "Peringatan", JOptionPane.WARNING_MESSAGE);
                } else {
                    try {
                        String sql = "INSERT INTO tbl_supplier (nama_supplier, asal_barang, tujuan, kode_barang, nama_barang, quantity, tgl_kirim) VALUES (?, ?, ?, ?, ?, ?, ?)";
                        java.sql.Connection conn = Koneksi.configDB();
                        java.sql.PreparedStatement pst = conn.prepareStatement(sql);
                        
                        pst.setString(1, namaSupp);
                        pst.setString(2, asal);
                        pst.setString(3, tujuan);
                        pst.setString(4, kodeBarang);
                        pst.setString(5, namaBarang);
                        pst.setString(6, qty);
                        pst.setString(7, tglKirim);
                        pst.execute();
                        
                        // Tampilkan di tabel layar supplier
                        String[] data = {namaSupp, asal, tujuan, kodeBarang, namaBarang, qty, tglKirim};
                        modelTabel.addRow(data);
                        
                        JOptionPane.showMessageDialog(FormSupplier.this, "Logistik Supplier Berhasil Disimpan ke MySQL!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
                        bersihkanForm();
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(FormSupplier.this, "Gagal Menyimpan ke DB: " + ex.getMessage());
                    }
                }
            }
        });


        // Logika Clear Form Input
        btnClear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                bersihkanForm();
            }
        });

        // Logika Tombol Kembali Manual (Menutup jendela ini dan kembali ke login)
        btnKembali.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new FormLogin().setVisible(true);
                dispose();
            }
        });
    }

    private void bersihkanForm() {
        txtNamaSupp.setText("");
        txtAsal.setText("");
        txtTujuan.setText("");
        txtKodeBarang.setText("");
        txtNamaBarang.setText("");
        txtQuantity.setText("");
        txtTglKirim.setText("DD-MM-YYYY");
        txtNamaSupp.requestFocus();
    }
}

