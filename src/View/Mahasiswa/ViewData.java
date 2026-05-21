package View.Mahasiswa;

import Controller.ControllerBuku;
import Model.Mahasiswa.ModelBuku;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ViewData extends JFrame {

    Integer baris;
    ControllerBuku controller;

    JLabel header = new JLabel("Perpustakaan Digital");
    JTable table;
    DefaultTableModel tableModel;
    JScrollPane scrollPane;

    JLabel labelJudul = new JLabel("Judul Buku");
    JLabel labelPenulis = new JLabel("Penulis");
    JLabel labelTahun = new JLabel("Tahun Terbit");
    JLabel labelAlur = new JLabel("Alur Cerita");
    JLabel labelBahasa = new JLabel("Gaya Bahasa");
    JLabel labelOrisinalitas = new JLabel("Orisinalitas");
    
    JTextField inputJudul = new JTextField();
    JTextField inputPenulis = new JTextField();
    JTextField inputTahun = new JTextField();
    JTextField inputAlur = new JTextField();
    JTextField inputBahasa = new JTextField();
    JTextField inputOrisinalitas = new JTextField();

    JButton tombolTambah = new JButton("Tambah");
    JButton tombolUpdate = new JButton("Update");
    JButton tombolDelete = new JButton("Delete");
    JButton tombolClear = new JButton("Clear");

    public ViewData() {
        tableModel = new DefaultTableModel();
        table = new JTable(tableModel);
        scrollPane = new JScrollPane(table);

        setTitle("Perpustakaan Digital");
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        setSize(900, 500);

        add(header);
        add(scrollPane);
        
        add(labelJudul);
        add(inputJudul);
        add(labelPenulis);
        add(inputPenulis);
        add(labelTahun);
        add(inputTahun);
        add(labelAlur);
        add(inputAlur);
        add(labelBahasa);
        add(inputBahasa);
        add(labelOrisinalitas);
        add(inputOrisinalitas);
        
        add(tombolTambah);
        add(tombolUpdate);
        add(tombolDelete);
        add(tombolClear);

        header.setBounds(20, 10, 200, 24);
        scrollPane.setBounds(20, 40, 500, 400);
        
        labelJudul.setBounds(540, 40, 100, 24);
        inputJudul.setBounds(650, 40, 200, 24);
        
        labelPenulis.setBounds(540, 70, 100, 24);
        inputPenulis.setBounds(650, 70, 200, 24);
        
        labelTahun.setBounds(540, 100, 100, 24);
        inputTahun.setBounds(650, 100, 200, 24);
        
        labelAlur.setBounds(540, 130, 100, 24);
        inputAlur.setBounds(650, 130, 200, 24);
        
        labelBahasa.setBounds(540, 160, 100, 24);
        inputBahasa.setBounds(650, 160, 200, 24);
        
        labelOrisinalitas.setBounds(540, 190, 100, 24);
        inputOrisinalitas.setBounds(650, 190, 200, 24);

        tombolTambah.setBounds(540, 240, 140, 40);
        tombolUpdate.setBounds(690, 240, 140, 40);
        tombolDelete.setBounds(540, 290, 140, 40);
        tombolClear.setBounds(690, 290, 140, 40);

        controller = new ControllerBuku(this);
        controller.showAllBuku();

        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                super.mouseClicked(e);
                baris = table.getSelectedRow();
                fillFormFromTable();
            }
        });

        tombolTambah.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controller.insertBuku();
            }
        });

        tombolUpdate.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (baris != null) {
                    controller.updateBuku();
                } else {
                    JOptionPane.showMessageDialog(null, "Data belum dipilih.");
                }
            }
        });

        tombolDelete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (baris != null) {
                    controller.deleteBuku(baris);
                    baris = null;
                    clearForm();
                } else {
                    JOptionPane.showMessageDialog(null, "Data belum dipilih.");
                }
            }
        });

        tombolClear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearForm();
            }
        });
    }

    private void fillFormFromTable() {
        if (baris != null) {
            inputJudul.setText(table.getValueAt(baris, 1).toString());
            inputPenulis.setText(table.getValueAt(baris, 2).toString());
            inputTahun.setText(table.getValueAt(baris, 3).toString());
            inputAlur.setText(table.getValueAt(baris, 4).toString());
            inputBahasa.setText(table.getValueAt(baris, 5).toString());
            inputOrisinalitas.setText(table.getValueAt(baris, 6).toString());
        }
    }

    private void clearForm() {
        inputJudul.setText("");
        inputPenulis.setText("");
        inputTahun.setText("");
        inputAlur.setText("");
        inputBahasa.setText("");
        inputOrisinalitas.setText("");
    }

    public JTable getTableBuku() {
        return table;
    }

    public String getInputJudul() {
        return inputJudul.getText();
    }

    public String getInputPenulis() {
        return inputPenulis.getText();
    }

    public String getInputTahun() {
        return inputTahun.getText();
    }

    public String getInputAlur() {
        return inputAlur.getText();
    }

    public String getInputBahasa() {
        return inputBahasa.getText();
    }

    public String getInputOrisinalitas() {
        return inputOrisinalitas.getText();
    }

    public void clearInputFields() {
        clearForm();
    }
}
