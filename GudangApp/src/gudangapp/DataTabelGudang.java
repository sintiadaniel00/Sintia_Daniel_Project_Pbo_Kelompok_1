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

public class DataTabelGudang extends JFrame {

    private JTable tblGudang;
    private DefaultTableModel modelTabel;
    private JButton btnHapusRow, btnHapusSemua, btnKembali; // Tambah variabel btnKembali

    public DataTabelGudang() {
        // Konfigurasi Window Tabel Besar
        setTitle("Log Data Seluruh Barang Masuk");
        setSize(850, 550); 
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); 
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Judul Jendela Tabel
        JLabel lblJudul = new JLabel("DATABASE BARANG MASUK GUDANG", JLabel.CENTER);
        lblJudul.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblJudul.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
        add(lblJudul, BorderLayout.NORTH);

        // Setup Tabel Utama
        String[] kolom = {"Tanggal", "Kode Barang", "Nama Barang", "Jumlah", "Supplier"};
        modelTabel = new DefaultTableModel(kolom, 0);
        tblGudang = new JTable(modelTabel);
        tblGudang.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tblGudang.setRowHeight(25); 

        JScrollPane scrollTabel = new JScrollPane(tblGudang);
        add(scrollTabel, BorderLayout.CENTER);

        // Panel Bawah: Tempat Tombol-Tombol Aksi
        JPanel pnlBawah = new JPanel(new BorderLayout());
        pnlBawah.setBorder(BorderFactory.createEmptyBorder(0, 15, 10, 15));
        
        // Sub-panel Kiri untuk Tombol Kembali
        JPanel pnlKiri = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 10));
        btnKembali = new JButton("← Kembali Tambah Barang");
        btnKembali.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnKembali.setBackground(new Color(0, 123, 255)); // Warna biru infomatif
        btnKembali.setForeground(Color.WHITE);
        pnlKiri.add(btnKembali);

        // Sub-panel Kanan untuk Tombol Hapus
        JPanel pnlKanan = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 10));
        btnHapusSemua = new JButton("Hapus Semua Data");
        btnHapusSemua.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnHapusSemua.setBackground(new Color(108, 117, 125)); 
        btnHapusSemua.setForeground(Color.WHITE);
        
        btnHapusRow = new JButton("Hapus Baris Terpilih");
        btnHapusRow.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnHapusRow.setBackground(new Color(220, 53, 69)); 
        btnHapusRow.setForeground(Color.WHITE);
        
        pnlKanan.add(btnHapusSemua);
        pnlKanan.add(btnHapusRow);
        
        // Gabungkan ke panel bawah utama
        pnlBawah.add(pnlKiri, BorderLayout.WEST);
        pnlBawah.add(pnlKanan, BorderLayout.EAST);
        add(pnlBawah, BorderLayout.SOUTH);

        // --- LOGIKA TOMBOL KEMBALI TAMBAH BARANG (BARU) ---
        btnKembali.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Menutup/menyembunyikan jendela tabel ini saja
                setVisible(false);
            }
        });

        // --- LOGIKA TOMBOL HAPUS BARIS TERPILIH ---
        btnHapusRow.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int barisDipilih = tblGudang.getSelectedRow();
                if (barisDipilih == -1) {
                    JOptionPane.showMessageDialog(DataTabelGudang.this, 
                            "Silakan klik/pilih salah satu baris pada tabel terlebih dahulu!", 
                            "Peringatan", JOptionPane.WARNING_MESSAGE);
                } else {
                    int konfirmasi = JOptionPane.showConfirmDialog(DataTabelGudang.this, 
                            "Apakah kamu yakin ingin menghapus data ini?", 
                            "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
                    
                    if (konfirmasi == JOptionPane.YES_OPTION) {
                        modelTabel.removeRow(barisDipilih);
                        JOptionPane.showMessageDialog(DataTabelGudang.this, 
                                "Data berhasil dihapus!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
                    }
                }
            }
        });

        // --- LOGIKA TOMBOL HAPUS SEMUA DATA ---
        btnHapusSemua.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (modelTabel.getRowCount() == 0) {
                    JOptionPane.showMessageDialog(DataTabelGudang.this, 
                            "Tabel sudah kosong, tidak ada data yang bisa dihapus!", 
                            "Informasi", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    int konfirmasi = JOptionPane.showConfirmDialog(DataTabelGudang.this, 
                            "PERINGATAN! Tindakan ini akan menghapus SELURUH data di tabel.\nApakah kamu yakin?", 
                            "Konfirmasi Hapus Semua", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
                    
                    if (konfirmasi == JOptionPane.YES_OPTION) {
                        modelTabel.setRowCount(0);
                        JOptionPane.showMessageDialog(DataTabelGudang.this, 
                                "Seluruh data tabel berhasil dibersihkan!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
                    }
                }
            }
        });
    }

    public void tambahDataKeTabel(String tanggal, String kode, String nama, String jumlah, String supplier) {
            String[] dataBaru = {tanggal, kode, nama, jumlah, supplier};
            modelTabel.addRow(dataBaru);
    }
}


