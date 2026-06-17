package id.ac.kampus.sembako.service;

import id.ac.kampus.sembako.dao.SembakoDAO;
import id.ac.kampus.sembako.dao.impl.SembakoDAOImpl;
import id.ac.kampus.sembako.entity.Sembako;
import java.util.List;

public class SembakoService {
    private SembakoDAO dao = new SembakoDAOImpl();

    private String rapihinTeks(String teks) {
        if (teks == null || teks.isEmpty()) return teks;
        return teks.substring(0, 1).toUpperCase() + teks.substring(1).toLowerCase();
    }

    public void save(Sembako s) {
        s.setNamaBarang(rapihinTeks(s.getNamaBarang()));
        s.setKategori(rapihinTeks(s.getKategori()));

        if (s.getStok() < 0) {
            System.out.println("[VALIDASI GAGAL] Stok barang tidak boleh minus!");
            return;
        }

        if (s.getHargaSatuan() <= 0) {
            System.out.println("[VALIDASI GAGAL] Harga satuan harus lebih dari Rp 0!");
            return;
        }

        dao.insert(s);
    }

    public List<Sembako> findAll() {
        return dao.findAll();
    }

    public void update(Sembako s) {
        s.setNamaBarang(rapihinTeks(s.getNamaBarang()));
        s.setKategori(rapihinTeks(s.getKategori()));

        if (s.getStok() < 0) {
            System.out.println("[VALIDASI GAGAL] Stok barang tidak boleh minus!");
            return;
        }

        if (s.getHargaSatuan() <= 0) {
            System.out.println("[VALIDASI GAGAL] Harga satuan harus lebih dari Rp 0!");
            return;
        }

        dao.update(s);
    }

    public void delete(int id) {
        dao.delete(id);
    }
}