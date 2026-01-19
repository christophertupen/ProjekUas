package com;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class Pelanggan {

    public static void insert(DataPelanggan p) {
        String sql
                = "INSERT INTO pelanggan(nama, layanan, berat, total) VALUES (?,?,?,?)";

        try (Connection c = Database.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, p.getNama());
            ps.setString(2, p.getLayanan());
            ps.setFloat(3, p.getBerat());
            ps.setFloat(4, p.getTotal());
            ps.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Gagal insert data: " + e.getMessage());
        }
    }

    public static void delete(String nama) {
        String sql = "DELETE FROM pelanggan WHERE nama = ?";

        try (Connection c = Database.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, nama);
            ps.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Gagal hapus data: " + e.getMessage());
        }
    }

    public static void update(DataPelanggan p, String namaLama) {
        String sql
                = "UPDATE pelanggan SET nama = ?, layanan = ?, berat = ?, total = ? WHERE nama = ?";

        try (Connection c = Database.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, p.getNama());
            ps.setString(2, p.getLayanan());
            ps.setFloat(3, p.getBerat());
            ps.setFloat(4, p.getTotal());
            ps.setString(5, namaLama);

            ps.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Gagal update data: " + e.getMessage());
        }
    }

    public static List<DataPelanggan> getAll() {
        List<DataPelanggan> list = new ArrayList<>();
        String sql = "SELECT * FROM pelanggan";

        try (Connection c = Database.getConnection(); Statement s = c.createStatement(); ResultSet rs = s.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new DataPelanggan(
                        rs.getString("nama"),
                        rs.getString("layanan"),
                        rs.getFloat("berat"),
                        rs.getFloat("total")
                ));
            }

        } catch (SQLException e) {
            System.err.println("Gagal ambil data: " + e.getMessage());
        }
        

        return list;
    }
}
