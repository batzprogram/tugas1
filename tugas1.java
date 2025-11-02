import java.util.Scanner;  // Import hanya sekali di bagian atas

class Menu {
    String nama;
    int harga;
    String kategori;

    // Konstruktor
    public Menu(String nama, int harga, String kategori) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }
}

public class tugas1 {
    
    // Daftar menu makanan dan minuman
    static Menu[] menuMakanan = {
        new Menu("Nasi Padang", 30000, "Makanan"),
        new Menu("Ayam Goreng", 25000, "Makanan"),
        new Menu("Soto Ayam", 35000, "Makanan"),
        new Menu("Mie Goreng", 20000, "Makanan")
    };
    
    static Menu[] menuMinuman = {
        new Menu("Teh Manis", 5000, "Minuman"),
        new Menu("Es Jeruk", 7000, "Minuman"),
        new Menu("Kopi Hitam", 10000, "Minuman"),
        new Menu("Jus Alpukat", 15000, "Minuman")
    };
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Menampilkan daftar menu makanan dan minuman
        tampilkanMenu();
        
        // Proses pemesanan
        int totalHarga = 0;
        int totalPajak = 0;
        int totalBiaya = 0;
        int totalDiskon = 0;
        
        // Meminta pengguna memasukkan pesanan
        System.out.println("Masukkan pesanan (format: NamaMenu = jumlah)");
        
        // Menerima input dari pengguna (asumsi maksimal 4 menu)
        for (int i = 0; i < 4; i++) {
            System.out.print("Pesan menu ke-" + (i + 1) + ": ");
            String input = scanner.nextLine();
            if (input.isEmpty()) {
                break; // Jika input kosong, berhenti
            }
            String[] parts = input.split(" = ");
            String namaMenu = parts[0];
            int jumlah = Integer.parseInt(parts[1]);
            
            // Cari menu yang sesuai di daftar makanan dan minuman
            int hargaMenu = 0;
            boolean ditemukan = false;
            for (Menu m : menuMakanan) {
                if (m.nama.equalsIgnoreCase(namaMenu)) {
                    hargaMenu = m.harga;
                    totalHarga += hargaMenu * jumlah;
                    ditemukan = true;
                    break;
                }
            }
            if (!ditemukan) {
                for (Menu m : menuMinuman) {
                    if (m.nama.equalsIgnoreCase(namaMenu)) {
                        hargaMenu = m.harga;
                        totalHarga += hargaMenu * jumlah;
                        ditemukan = true;
                        break;
                    }
                }
            }
            if (!ditemukan) {
                System.out.println("Menu tidak ditemukan: " + namaMenu);
            }
        }
        
        // Menghitung pajak (10%) dan biaya pelayanan
        totalPajak = (int) (totalHarga * 0.1);
        totalBiaya = totalHarga + totalPajak + 20000;
        
        // Menghitung diskon jika ada
        if (totalHarga > 100000) {
            totalDiskon = (int) (totalHarga * 0.1);
            totalBiaya -= totalDiskon;
        }
        
        // Penawaran beli satu gratis satu untuk minuman jika total biaya lebih dari 50.000
        boolean beliSatuGratisSatu = totalHarga > 50000;
        
        // Menampilkan struk pesanan
        cetakStruk(totalHarga, totalPajak, totalBiaya, totalDiskon, beliSatuGratisSatu);
    }
    
    // Menampilkan daftar menu
    static void tampilkanMenu() {
        System.out.println("Menu Makanan:");
        for (Menu m : menuMakanan) {
            System.out.println(m.nama + " - Rp" + m.harga);
        }
        
        System.out.println("\nMenu Minuman:");
        for (Menu m : menuMinuman) {
            System.out.println(m.nama + " - Rp" + m.harga);
        }
        System.out.println();
    }
    
    // Mencetak struk
    static void cetakStruk(int totalHarga, int totalPajak, int totalBiaya, int totalDiskon, boolean beliSatuGratisSatu) {
        System.out.println("\n--- Struk Pesanan ---");
        System.out.println("Total Harga: Rp" + totalHarga);
        System.out.println("Pajak 10%: Rp" + totalPajak);
        System.out.println("Biaya Pelayanan: Rp20000");
        
        if (totalDiskon > 0) {
            System.out.println("Diskon 10%: Rp" + totalDiskon);
        }
        
        if (beliSatuGratisSatu) {
            System.out.println("Penawaran Beli 1 Gratis 1 Minuman");
        }
        
        System.out.println("Total Biaya: Rp" + totalBiaya);
        System.out.println("\nTerima kasih telah berkunjung!");
    }
}
