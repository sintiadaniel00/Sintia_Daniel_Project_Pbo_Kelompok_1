/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gudangapp;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class FormLaporan extends JFrame {

    private JTable tblLaporan;
    private DefaultTableModel modelTabel;
    private JTextField txtCari;
    private JButton btnCetak, btnKembali;
    private TableRowSorter<DefaultTableModel> rowSorter;

    public FormLaporan() {
        // Konfigurasi Window Jendela Laporan
        setTitle("Laporan Penerimaan Barang Gudang");
        setSize(850, 550);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // 1. Bagian Atas: Judul dan Panel Pencarian Data
        JPanel pnlAtas = new JPanel(new BorderLayout(5, 5));
        pnlAtas.setBorder(BorderFactory.createEmptyBorder(15, 15, 10, 15));

        JLabel lblJudul = new JLabel("LAPORAN PENERIMAAN BARANG MASUK", JLabel.CENTER);
        lblJudul.setFont(new Font("Segoe UI", Font.BOLD, 18));
        pnlAtas.add(lblJudul, BorderLayout.NORTH);

        // Sub-panel Cari Barang
        JPanel pnlCari = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 5));
        pnlCari.add(new JLabel("Cari Nama/Kode/Supplier: "));
        txtCari = new JTextField(20);
        pnlCari.add(txtCari);
        pnlAtas.add(pnlCari, BorderLayout.SOUTH);

        add(pnlAtas, BorderLayout.NORTH);

        // 2. Bagian Tengah: Tabel Laporan Penerimaan (Sama dengan DataTabelGudang)
        String[] kolom = {"Tanggal", "Kode Barang", "Nama Barang", "Jumlah", "Supplier"};
        modelTabel = new DefaultTableModel(kolom, 0);
        tblLaporan = new JTable(modelTabel);
        tblLaporan.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tblLaporan.setRowHeight(25);

        rowSorter = new TableRowSorter<>(modelTabel);
        tblLaporan.setRowSorter(rowSorter);

        JScrollPane scrollTabel = new JScrollPane(tblLaporan);
        scrollTabel.setBorder(BorderFactory.createEmptyBorder(0, 15, 0, 15));
        add(scrollTabel, BorderLayout.CENTER);

        // 3. Bagian Bawah: Tombol Cetak dan Navigasi Kembali
        JPanel pnlBawah = new JPanel(new BorderLayout());
        pnlBawah.setBorder(BorderFactory.createEmptyBorder(10, 15, 15, 15));

        btnKembali = new JButton("← Kembali");
        btnKembali.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnKembali.setBackground(new Color(108, 117, 125));
        btnKembali.setForeground(Color.WHITE);

        btnCetak = new JButton("Cetak Laporan (Print)");
        btnCetak.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnCetak.setBackground(new Color(40, 167, 69)); 
        btnCetak.setForeground(Color.WHITE);

        pnlBawah.add(btnKembali, BorderLayout.WEST);
        pnlBawah.add(btnCetak, BorderLayout.EAST);
        add(pnlBawah, BorderLayout.SOUTH);

        // --- LOGIKA PROGRAM (ACTION LISTENERS) ---

        // Filter Pencarian Otomatis
        txtCari.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                String teks = txtCari.getText();
                if (teks.trim().length() == 0) {
                    rowSorter.setRowFilter(null);
                } else {
                    rowSorter.setRowFilter(RowFilter.regexFilter("(?i)" + teks));
                }
            }
        });

        // Cetak Dokumen
        btnCetak.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    boolean lengkap = tblLaporan.print(JTable.PrintMode.FIT_WIDTH, 
                            new java.text.MessageFormat("Laporan Penerimaan Gudang"), 
                            new java.text.MessageFormat("Halaman {0}"));
                    if (lengkap) {
                        JOptionPane.showMessageDialog(FormLaporan.this, "Proses cetak dokumen selesai!", "Informasi", JOptionPane.INFORMATION_MESSAGE);
                    }
                } catch (java.awt.print.PrinterException ex) {
                    JOptionPane.showMessageDialog(FormLaporan.this, "Gagal mencetak: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        btnKembali.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });
    }

    // Fungsi Kunci: Menerima data kiriman dari form input Admin agar sinkron
    public void tambahDataKeLaporan(String tanggal, String kode, String nama, String jumlah, String supplier) {
        String[] dataBaru = {tanggal, kode, nama, jumlah, supplier};
        modelTabel.addRow(dataBaru);
    }
}
