package com.mycompany.mavenproject1;

import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;

public class Koneksi {

    private static Connection koneksi;

    public static Connection connect() {

        try {

            if (koneksi == null || koneksi.isClosed()) {

                String url = "jdbc:mysql://localhost:3306/tutorialjava";
                String user = "root";
                String password = "";

                Class.forName("com.mysql.cj.jdbc.Driver");

                koneksi = DriverManager.getConnection(
                        url,
                        user,
                        password
                );

                System.out.println("Koneksi Berhasil");
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    null,
                    "Koneksi Gagal : " + e.getMessage()
            );
        }

        return koneksi;
    }
}