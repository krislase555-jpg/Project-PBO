package com.gudang.dao;

import com.gudang.config.DatabaseConnection;
import java.sql.*;

public class BarangDAO {

    // tambah barang
    public void tambahBarang(String id, String nama, int stok) {

        try {
            Connection conn = DatabaseConnection.connect();

            String sql =
                    "INSERT INTO barang(id_barang,nama_barang,stok) VALUES(?,?,?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, id);
            ps.setString(2, nama);
            ps.setInt(3, stok);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // edit barang
    public void editBarang(String id, String nama, int stok) {

        try {
            Connection conn = DatabaseConnection.connect();

            String sql =
                    "UPDATE barang SET nama_barang=?, stok=? WHERE id_barang=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, nama);
            ps.setInt(2, stok);
            ps.setString(3, id);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // hapus barang
    public void hapusBarang(String id) {

        try {
            Connection conn = DatabaseConnection.connect();

            String sql =
                    "DELETE FROM barang WHERE id_barang=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, id);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // stok masuk
    public void barangMasuk(String id, int jumlah) {

        try {
            Connection conn = DatabaseConnection.connect();

            String sql =
                    "UPDATE barang SET stok = stok + ? WHERE id_barang=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, jumlah);
            ps.setString(2, id);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // stok keluar
    public void barangKeluar(String id, int jumlah) {

        try {
            Connection conn = DatabaseConnection.connect();

            String sql =
                    "UPDATE barang SET stok = stok - ? WHERE id_barang=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, jumlah);
            ps.setString(2, id);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // tampil semua barang
    public ResultSet getDataBarang() {

        try {
            Connection conn = DatabaseConnection.connect();

            String sql = "SELECT * FROM barang";

            Statement st = conn.createStatement();

            return st.executeQuery(sql);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    // cari barang
    public ResultSet cariBarang(String keyword) {

        try {
            Connection conn = DatabaseConnection.connect();

            String sql =
                    "SELECT * FROM barang WHERE id_barang LIKE ? OR nama_barang LIKE ?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");

            return ps.executeQuery();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}