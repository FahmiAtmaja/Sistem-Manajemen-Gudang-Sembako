package id.ac.kampus.sembako.main;

import id.ac.kampus.sembako.entity.Sembako;
import id.ac.kampus.sembako.service.SembakoService;

import java.util.List;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SembakoService service = new SembakoService();
        int pilihan = 0;

        while (pilihan != 5) {
            System.out.println("\n=== SISTEM MANAJEMEN GUDANG SEMBAKO ===");
            System.out.println("1. Tambah Barang Masuk");
            System.out.println("2. Cek Stok Gudang");
            System.out.println("3. Update Stok / Harga");
            System.out.println("4. Tarik Barang dari Gudang (Hapus)");
            System.out.println("5. Tutup Warung (Keluar)");
            System.out.print("Pilih menu (1-5): ");

            try {
                pilihan = scanner.nextInt();
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println("[ERROR] Masukkan angka yang bener!");
                scanner.nextLine();
                continue;
            }

            switch (pilihan) {
                case 1:
                    System.out.print("Nama Barang (misal: Beras Pandan Wangi): "); 
                    String nama = scanner.nextLine();
                    
                    System.out.print("Kategori (misal: Karbohidrat/Bumbu/Minyak): "); 
                    String kategori = scanner.nextLine();
                    
                    System.out.print("Jumlah Stok Masuk: "); 
                    int stok = scanner.nextInt();
                    
                    System.out.print("Harga Satuan (Rp): "); 
                    double harga = scanner.nextDouble();
                    scanner.nextLine();
                    
                    Sembako barangBaru = new Sembako(nama, kategori, stok, harga);
                    service.save(barangBaru); 
                    break;

                case 2:
                    System.out.println("\n--- DAFTAR STOK GUDANG SAAT INI ---");
                    List<Sembako> daftar = service.findAll();
                    
                    if (daftar.isEmpty()) {
                        System.out.println("Gudang masih kosong melompong. Ayo kulakan!");
                    } else {
                        for (Sembako s : daftar) {
                            // Pake printf biar tampilan harga ada pemisah ribuannya
                            System.out.printf("ID: %d | Barang: %s | Kategori: %s | Stok: %d | Harga: Rp%,.0f\n", 
                                s.getId(), s.getNamaBarang(), s.getKategori(), s.getStok(), s.getHargaSatuan());
                        }
                    }
                    break;

                case 3:
                    System.out.print("Masukkan ID Barang yang mau di-update: ");
                    int idUpdate = scanner.nextInt();
                    scanner.nextLine();
                    
                    System.out.print("Nama Barang Baru: "); String newNama = scanner.nextLine();
                    System.out.print("Kategori Baru: "); String newKategori = scanner.nextLine();
                    System.out.print("Update Jumlah Stok: "); int newStok = scanner.nextInt();
                    System.out.print("Update Harga Satuan (Rp): "); double newHarga = scanner.nextDouble();
                    scanner.nextLine();
                    
                    Sembako barangUpdate = new Sembako(newNama, newKategori, newStok, newHarga);
                    barangUpdate.setId(idUpdate);
                    
                    service.update(barangUpdate);
                    break;

                case 4:
                    System.out.print("Masukkan ID Barang yang mau dihapus: ");
                    int idDel = scanner.nextInt();
                    scanner.nextLine();
                    
                    service.delete(idDel);
                    break;

                case 5:
                    System.out.println("Warung ditutup. Waktunya istirahat!");
                    break;

                default:
                    System.out.println("[PERINGATAN] Pilihan menu ga valid woy!");
            }
        }
        scanner.close();
    }
}