package com.mycompany.mavenproject1;

import java.awt.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class FormSiswa extends JFrame {

    private JTextField txtNis;
    private JTextField txtNama;

    private JComboBox<String> cbJurusan;
    private JComboBox<String> cbJK;

    private JTextArea txtAlamat;

    private JButton btnSimpan;
    private JButton btnUpdate;
    private JButton btnHapus;
    private JButton btnReset;

    private JTable table;
    private DefaultTableModel model;

    public FormSiswa() {
        initComponents();
        tampilData();
    }

    private void initComponents() {

        setTitle("CRUD Data Siswa");
        setSize(1100, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panelKiri = new JPanel(new GridBagLayout());
        panelKiri.setPreferredSize(new Dimension(350, 0));
        panelKiri.setBorder(
                BorderFactory.createTitledBorder("Form Data Siswa"));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        txtNis = new JTextField(20);
        txtNama = new JTextField(20);

        cbJurusan = new JComboBox<>(new String[]{
            "Ilmu Komputer",
            "Hukum",
            "Peternakan",
            "PIPG"
        });

        cbJK = new JComboBox<>(new String[]{
            "Laki-Laki",
            "Perempuan"
        });

        txtAlamat = new JTextArea(5, 20);
        txtAlamat.setLineWrap(true);

        JScrollPane alamatScroll =
                new JScrollPane(txtAlamat);

        gbc.gridx = 0;
        gbc.gridy = 0;
        panelKiri.add(new JLabel("NIS"), gbc);

        gbc.gridx = 1;
        panelKiri.add(txtNis, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        panelKiri.add(new JLabel("Nama"), gbc);

        gbc.gridx = 1;
        panelKiri.add(txtNama, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        panelKiri.add(new JLabel("Jurusan"), gbc);

        gbc.gridx = 1;
        panelKiri.add(cbJurusan, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        panelKiri.add(new JLabel("Jenis Kelamin"), gbc);

        gbc.gridx = 1;
        panelKiri.add(cbJK, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        panelKiri.add(new JLabel("Alamat"), gbc);

        gbc.gridx = 1;
        panelKiri.add(alamatScroll, gbc);

        btnSimpan = new JButton("Simpan");
        btnUpdate = new JButton("Update");
        btnHapus = new JButton("Hapus");
        btnReset = new JButton("Reset");

        JPanel panelButton = new JPanel();

        panelButton.add(btnSimpan);
        panelButton.add(btnUpdate);
        panelButton.add(btnHapus);
        panelButton.add(btnReset);

        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;

        panelKiri.add(panelButton, gbc);

        model = new DefaultTableModel(
                new String[]{
                    "NIS",
                    "Nama",
                    "Jurusan",
                    "JK",
                    "Alamat"
                }, 0);

        table = new JTable(model);
        table.setRowHeight(25);

        JScrollPane tableScroll =
                new JScrollPane(table);

        setLayout(new BorderLayout());

        add(panelKiri, BorderLayout.WEST);
        add(tableScroll, BorderLayout.CENTER);

        btnSimpan.addActionListener(e -> simpanData());
        btnUpdate.addActionListener(e -> updateData());
        btnHapus.addActionListener(e -> hapusData());
        btnReset.addActionListener(e -> resetForm());

        table.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()
                    && table.getSelectedRow() != -1) {

                int row = table.getSelectedRow();

                txtNis.setText(
                        model.getValueAt(row, 0).toString());

                txtNama.setText(
                        model.getValueAt(row, 1).toString());

                cbJurusan.setSelectedItem(
                        model.getValueAt(row, 2).toString());

                cbJK.setSelectedItem(
                        model.getValueAt(row, 3).toString());

                txtAlamat.setText(
                        model.getValueAt(row, 4).toString());
            }
        });

        setVisible(true);
    }

    private void simpanData() {

        try {

            Connection conn = Koneksi.connect();

            String sql =
                    "INSERT INTO siswa VALUES (?,?,?,?,?)";

            PreparedStatement pst =
                    conn.prepareStatement(sql);

            pst.setString(1, txtNis.getText());
            pst.setString(2, txtNama.getText());
            pst.setString(3, cbJurusan.getSelectedItem().toString());
            pst.setString(4, cbJK.getSelectedItem().toString());
            pst.setString(5, txtAlamat.getText());

            pst.executeUpdate();

            JOptionPane.showMessageDialog(
                    this,
                    "Data berhasil disimpan");

            tampilData();
            resetForm();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage());
        }
    }

    private void updateData() {

        try {

            Connection conn = Koneksi.connect();

            String sql =
                    "UPDATE siswa SET "
                    + "nama=?,"
                    + "jurusan=?,"
                    + "jk=?,"
                    + "alamat=? "
                    + "WHERE nis=?";

            PreparedStatement pst =
                    conn.prepareStatement(sql);

            pst.setString(1, txtNama.getText());
            pst.setString(2, cbJurusan.getSelectedItem().toString());
            pst.setString(3, cbJK.getSelectedItem().toString());
            pst.setString(4, txtAlamat.getText());
            pst.setString(5, txtNis.getText());

            pst.executeUpdate();

            JOptionPane.showMessageDialog(
                    this,
                    "Data berhasil diupdate");

            tampilData();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage());
        }
    }

    private void hapusData() {

        try {

            Connection conn = Koneksi.connect();

            String sql =
                    "DELETE FROM siswa WHERE nis=?";

            PreparedStatement pst =
                    conn.prepareStatement(sql);

            pst.setString(1, txtNis.getText());

            pst.executeUpdate();

            JOptionPane.showMessageDialog(
                    this,
                    "Data berhasil dihapus");

            tampilData();
            resetForm();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage());
        }
    }

    private void tampilData() {

        model.setRowCount(0);

        try {

            Connection conn = Koneksi.connect();

            Statement st =
                    conn.createStatement();

            ResultSet rs =
                    st.executeQuery(
                            "SELECT * FROM siswa");

            while (rs.next()) {

                model.addRow(new Object[]{
                    rs.getString("nis"),
                    rs.getString("nama"),
                    rs.getString("jurusan"),
                    rs.getString("jk"),
                    rs.getString("alamat")
                });
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage());
        }
    }

    private void resetForm() {

        txtNis.setText("");
        txtNama.setText("");
        txtAlamat.setText("");

        cbJurusan.setSelectedIndex(0);
        cbJK.setSelectedIndex(0);

        txtNis.requestFocus();
    }
}