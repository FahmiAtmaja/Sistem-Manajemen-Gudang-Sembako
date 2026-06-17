package id.ac.kampus.sembako.dao.impl;

import id.ac.kampus.sembako.config.DatabaseConfig;
import id.ac.kampus.sembako.dao.SembakoDAO;
import id.ac.kampus.sembako.entity.Sembako;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SembakoDAOImpl implements SembakoDAO {

    @Override
    public void insert(Sembako s) {
        String sql = "INSERT INTO barang_sembako (nama_barang, kategori, stok, harga_satuan) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, s.getNamaBarang());
            ps.setString(2, s.getKategori());
            ps.setInt(3, s.getStok());
            ps.setDouble(4, s.getHargaSatuan());
            ps.executeUpdate();
            System.out.println("[INFO] Barang sembako berhasil masuk gudang!");
            
        } catch (SQLException e) {
            System.out.println("Gagal nambah barang: " + e.getMessage());
        }
    }

    @Override
    public List<Sembako> findAll() {
        List<Sembako> list = new ArrayList<>();
        String sql = "SELECT * FROM barang_sembako";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                Sembako s = new Sembako(
                    rs.getString("nama_barang"),
                    rs.getString("kategori"),
                    rs.getInt("stok"),
                    rs.getDouble("harga_satuan")
                );
                s.setId(rs.getInt("id"));
                list.add(s);
            }
        } catch (SQLException e) {
            System.out.println("Gagal narik data gudang: " + e.getMessage());
        }
        return list;
    }

    @Override
    public void update(Sembako s) {
        String sql = "UPDATE barang_sembako SET nama_barang = ?, kategori = ?, stok = ?, harga_satuan = ? WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, s.getNamaBarang());
            ps.setString(2, s.getKategori());
            ps.setInt(3, s.getStok());
            ps.setDouble(4, s.getHargaSatuan());
            ps.setInt(5, s.getId());
            
            ps.executeUpdate();
            System.out.println("[INFO] Data stok/harga berhasil di-update!");
            
        } catch (SQLException e) {
            System.out.println("Gagal update data: " + e.getMessage());
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM barang_sembako WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("[INFO] Barang resmi dihapus dari sistem gudang!");
            
        } catch (SQLException e) {
            System.out.println("Gagal hapus data: " + e.getMessage());
        }
    }
}