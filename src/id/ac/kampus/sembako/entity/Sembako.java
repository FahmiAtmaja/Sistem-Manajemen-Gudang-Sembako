package id.ac.kampus.sembako.entity;

public class Sembako {
    private int id;
    private String namaBarang;
    private String kategori;
    private int stok;
    private double hargaSatuan;

    public Sembako() {}

    public Sembako(String namaBarang, String kategori, int stok, double hargaSatuan) {
        this.namaBarang = namaBarang;
        this.kategori = kategori;
        this.stok = stok;
        this.hargaSatuan = hargaSatuan;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getNamaBarang() { return namaBarang; }
    public void setNamaBarang(String namaBarang) { this.namaBarang = namaBarang; }
    
    public String getKategori() { return kategori; }
    public void setKategori(String kategori) { this.kategori = kategori; }
    
    public int getStok() { return stok; }
    public void setStok(int stok) { this.stok = stok; }
    
    public double getHargaSatuan() { return hargaSatuan; }
    public void setHargaSatuan(double hargaSatuan) { this.hargaSatuan = hargaSatuan; }
}