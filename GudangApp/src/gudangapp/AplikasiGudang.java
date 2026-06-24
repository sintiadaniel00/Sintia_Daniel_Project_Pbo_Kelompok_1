/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gudangapp;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AplikasiGudang extends JFrame {

    private JTextField txtKode, txtNama, txtJumlah, txtSupplier, txtTglTerima; 
    private JButton btnSimpan, btnClear, btnLihatTabel, btnLaporan; 
    
    private DataTabelGudang jendelaTabel;
    private FormLaporan jendelaLaporan; 

    public AplikasiGudang() {
        jendelaTabel = new DataTabelGudang();
        jendelaLaporan = new FormLaporan(); 

        // Konfigurasi Window Input Utama Admin
        setTitle("Form Entri Gudang - Admin Panel");
        setSize(500, 480); // Tinggi disesuaikan sedikit karena ada tambahan Menu Bar di atas
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // ==================================================
        //       PROSES MEMBUAT MENU BAR EXIT (BARU)
        // ==================================================
        JMenuBar menuBar = new JMenuBar();
        JMenu menuAksi = new JMenu("Opsi");
        JMenuItem itemLogout = new JMenuItem("Exit / Kembali ke Login");
        
        menuAksi.add(itemLogout);
        menuBar.add(menuAksi);
        setJMenuBar(menuBar);
        // ==================================================

        // Judul Aplikasi
        JLabel lblJudul = new JLabel("FORM ENTRI BARANG MASUK", JLabel.CENTER);
        lblJudul.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblJudul.setBorder(BorderFactory.createEmptyBorder(15, 10, 10, 10));
        add(lblJudul, BorderLayout.NORTH);

        // Panel Input Form
        JPanel pnlInput = new JPanel(new GridBagLayout());
        pnlInput.setBorder(BorderFactory.createTitledBorder("Input Data Barang"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(6, 10, 6, 10);

        // Baris 1: Tanggal Penerimaan
        gbc.gridx = 0; gbc.gridy = 0; pnlInput.add(new JLabel("Tanggal Terima:"), gbc);
        gbc.gridx = 1; txtTglTerima = new JTextField(15); 
        txtTglTerima.setText("DD-MM-YYYY"); 
        pnlInput.add(txtTglTerima, gbc);

        // Baris 2: Kode Barang
        gbc.gridx = 0; gbc.gridy = 1; pnlInput.add(new JLabel("Kode Barang:"), gbc);
        gbc.gridx = 1; txtKode = new JTextField(15); pnlInput.add(txtKode, gbc);

        // Baris 3: Nama Barang
        gbc.gridx = 0; gbc.gridy = 2; pnlInput.add(new JLabel("Nama Barang:"), gbc);
        gbc.gridx = 1; txtNama = new JTextField(15); pnlInput.add(txtNama, gbc);

        // Baris 4: Jumlah Masuk
        gbc.gridx = 0; gbc.gridy = 3; pnlInput.add(new JLabel("Jumlah Masuk:"), gbc);
        gbc.gridx = 1; txtJumlah = new JTextField(15); pnlInput.add(txtJumlah, gbc);

        // Baris 5: Nama Supplier
        gbc.gridx = 0; gbc.gridy = 4; pnlInput.add(new JLabel("Nama Supplier:"), gbc);
        gbc.gridx = 1; txtSupplier = new JTextField(15); pnlInput.add(txtSupplier, gbc);

        add(pnlInput, BorderLayout.CENTER);

        // Panel Tombol di Bagian Bawah
        JPanel pnlBawahKombinasi = new JPanel(new GridLayout(2, 1, 5, 5));
        pnlBawahKombinasi.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));
        
        JPanel pnlTombol1 = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        btnSimpan = new JButton("Simpan Data");
        btnClear = new JButton("Clear Form");
        pnlTombol1.add(btnSimpan);
        pnlTombol1.add(btnClear);

        JPanel pnlTombol2 = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        btnLihatTabel = new JButton("Lihat Tabel Data");
        btnLaporan = new JButton("Laporan Penerimaan"); 
        pnlTombol2.add(btnLihatTabel);
        pnlTombol2.add(btnLaporan);

        pnlBawahKombinasi.add(pnlTombol1);
        pnlBawahKombinasi.add(pnlTombol2);
        add(pnlBawahKombinasi, BorderLayout.SOUTH);

        // --- LOGIKA TOMBOL & MENU ---

        // Logika Menu Exit / Kembali ke Login (BARU)
        itemLogout.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Menutup semua jendela opsional yang mungkin masih terbuka
                jendelaTabel.dispose();
                jendelaLaporan.dispose();
                
                // Membuka kembali Form Login baru
                new FormLogin().setVisible(true);
                
                // Menutup panel admin saat ini
                dispose();
            }
        });

        btnSimpan.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String tanggal = txtTglTerima.getText();
                String kode = txtKode.getText();
                String nama = txtNama.getText();
                String jumlah = txtJumlah.getText();
                String supplier = txtSupplier.getText();

                if (tanggal.isEmpty() || kode.isEmpty() || nama.isEmpty() || jumlah.isEmpty() || supplier.isEmpty()) {
                    JOptionPane.showMessageDialog(AplikasiGudang.this, "Semua form input wajib diisi!", "Peringatan", JOptionPane.WARNING_MESSAGE);
                } else {
                    try {
                        // Perintah SQL untuk menyimpan data ke phpMyAdmin
                        String sql = "INSERT INTO tbl_barang_masuk (tanggal, kode_barang, nama_barang, jumlah, supplier) VALUES (?, ?, ?, ?, ?)";
                        java.sql.Connection conn = Koneksi.configDB();
                        java.sql.PreparedStatement pst = conn.prepareStatement(sql);
                        
                        pst.setString(1, tanggal);
                        pst.setString(2, kode);
                        pst.setString(3, nama);
                        pst.setString(4, jumlah);
                        pst.setString(5, supplier);
                        pst.execute();
                        
                        // Kirim visual ke tabel & laporan layar agar sinkron
                        jendelaTabel.tambahDataKeTabel(tanggal, kode, nama, jumlah, supplier);
                        jendelaLaporan.tambahDataKeLaporan(tanggal, kode, nama, jumlah, supplier);
                        
                        JOptionPane.showMessageDialog(AplikasiGudang.this, "Data Berhasil Disimpan Permanen ke MySQL Database!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
                        bersihkanForm();
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(AplikasiGudang.this, "Gagal Menyimpan ke DB: " + ex.getMessage());
                    }
                }
            }
        });

        btnClear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                bersihkanForm();
            }
        });

        btnLihatTabel.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                jendelaTabel.setVisible(true);
            }
        });

        btnLaporan.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                jendelaLaporan.setVisible(true);
            }
        });
    }

    private void bersihkanForm() {
        txtTglTerima.setText("DD-MM-YYYY");
        txtKode.setText("");
        txtNama.setText("");
        txtJumlah.setText("");
        txtSupplier.setText("");
        txtTglTerima.requestFocus();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new AplikasiGudang().setVisible(true);
            }
        });
    }
}






