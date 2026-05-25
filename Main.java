import java.util.Scanner;

public class Main {
    static Scanner input = new Scanner(System.in);

    static Menu[] daftarMenu = new Menu[100];
    static int jumlahMenu = 0;
    public static void main(String[] args) {
        tambahMenuAwal();
        int pilihan;
        do {
            garis();
            System.err.println("APLIKASI RESTORAN");
            garis();
            System.out.println("1. Menu Pelanggan");
            System.err.println("2.Manajemen Menu");
            System.err.println("3.Keluar");

            pilihan = inputAngka("Pilih menu: ");
            switch (pilihan) {
                case 1:
                    menuPelanggan();
                    break;
                case 2:
                    manajemenMenu();
                    break;
                case 3:
                    System.out.println("Terima kasih telah menggunakan aplikasi ini!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid. Silakan coba lagi.");
            }
    } while (pilihan !=3);
        
    
}
//Data awal Menu

static void tambahMenuAwal(){
    tambahMenuBaru("Nasi Goreng", 25000, "Makanan");
    tambahMenuBaru("Mie Ayam", 20000, "Makanan");
    tambahMenuBaru("Sate Ayam", 30000, "Makanan");
    tambahMenuBaru("Bakso", 22000, "Makanan");

   
    tambahMenuBaru("Es Teh", 10000, "Minuman");
    tambahMenuBaru("Jus Jeruk", 15000, "Minuman");
    tambahMenuBaru("Kopi", 18000, "Minuman");
    tambahMenuBaru("Susu", 12000, "Minuman");
}

static void tambahMenuBaru(String nama, int harga, String kategori) {
    daftarMenu[jumlahMenu] = new Menu(nama, harga, kategori);
    jumlahMenu++;
}

//tampilakn menu

static void tampilkanMenu(){
    garis();
    System.out.println("DAFTAR MENU:");
    garis();

    tampilkanKategori("Makanan");

    garis();
    System.out.println("DAFTAR MINUMAN:");
    garis();
    tampilkanKategori("Minuman");
}

static void tampilkanKategori(String kategori) {
    for (int i = 0; i < jumlahMenu; i++) {
        if (daftarMenu[i].kategori.equalsIgnoreCase(kategori)) {
           System.out.printf(
            "%d. %s - Rp%d\n", 
            (i + 1),
            daftarMenu[i].nama, 
            daftarMenu[i].harga);
        }
    }
}

// Menu pelanggan
static void menuPelanggan() {
String[] pesanan = new String[100];
int[] jumlahPesanan = new int[100];
int totalPesanan = 0;

String lagi;
do {
    tampilkanMenu();
    int pilihanMenu;
    while (true) {
        pilihanMenu = inputAngka("Pilih Nomor Menu:");

        if (pilihanMenu >= 1 && 
            pilihanMenu <= jumlahMenu
        ){
            break;
        }
System.out.println("Menu tida tersedia");

        
    }
    int jumlah = inputAngka("Jumlah Pesanan: ");
    pesanan[totalPesanan] = daftarMenu[pilihanMenu - 1].nama;
    jumlahPesanan[totalPesanan] = jumlah;
    totalPesanan++;
    System.out.print("Pesan lagi? (ya/tidak): ");

    lagi = input.nextLine();
} while (lagi.equalsIgnoreCase("ya"));
hitungTotal(pesanan, jumlahPesanan, totalPesanan);
}

//hitung total pesanan
static void hitungTotal(String[] pesanan, int[] jumlahPesanan, int totalPesanan) {
    int subtotal = 0;
    int minumanTermurah = Integer.MAX_VALUE;

    garis();
    System.out.println("STRUK PEMBAYARAN:");
    garis();
    for (int i = 0; i < totalPesanan; i++) {
        for (int j = 0; j < jumlahMenu; j++) {
            if (pesanan[i].equalsIgnoreCase(daftarMenu[j].nama)) {
            int totalItem = daftarMenu[j].harga * jumlahPesanan[i];
            subtotal += totalItem;
            System.out.printf("%s x%d - Rp%d\n", pesanan[i], jumlahPesanan[i], totalItem);
            if (daftarMenu[j].kategori.equalsIgnoreCase("Minuman")) {
                if (daftarMenu[j].harga < minumanTermurah) {
                    minumanTermurah = daftarMenu[j].harga;
                }
            }

    }

        }
    }
    garis();
    int diskon = 0;
    if (subtotal > 100000){
        diskon = subtotal * 10 / 100;
        System.out.println("Diskon 10%: Rp" + diskon);

    }
    int promo = 0;
    if(subtotal > 50000 && minumanTermurah != Integer.MAX_VALUE){
        promo = minumanTermurah;
        System.out.println("Promo Minuman Gratis: Rp" + promo);
    }
    int totalSetelahDiskon = subtotal - diskon - promo;
    int pajak = totalSetelahDiskon * 10 / 100;
    int pelayanan = 20000;
    int totalBayar = totalSetelahDiskon + pajak + pelayanan;
    System.out.println("Subtotal: Rp" + subtotal);
    System.out.println("pajak 10%: Rp" + pajak);
    System.out.println("Biaya Pelayanan: Rp" + pelayanan);
    System.out.println("TOTAL BAYAR: Rp" + totalBayar);
    garis();
}
// Manejemen Menu
static void manajemenMenu() {
int pilihan;    
do{
    garis();
    System.out.println("MANAJEMEN MENU");
    garis();

    System.out.println("1. Tambah Menu Baru");
    System.out.println("2. ubah Harga");
    System.out.println("3. Hapus Menu");
    System.out.println("Lihat Menu");
    System.out.println("Kembali");

    pilihan = inputAngka("Pilih: ");
switch (pilihan) {
    case 1:
        tambahMenu();
        break;
    case 2:
        ubahHarga();
        break;
        case 3:
        hapusMenu();
        break;
        case 4:
        tampilkanMenu();
        break;
        case 5:
        break;
    default:
        System.out.println("Pilihan tidak valid. Silakan coba lagi.");
}

} while (pilihan != 5);

}
    
//tambah menu

static void tambahMenu(){
    String lagi;
    do {
        System.out.println("Nama Menu: ");
        String nama = input.nextLine();

        int harga = inputAngka("Harga Menu: ");
        System.out.println("Kategori (Makanan/Minuman): ");

        String kategori = input.nextLine();
        tambahMenuBaru(nama, harga, kategori);
        System.out.println("Menu berhasil ditambahkan!");
        System.out.println("Tambah menu lagi? (ya/tidak): ");
        lagi = input.nextLine();
    } while (lagi.equalsIgnoreCase("ya"));

}

//ubah harga
static void ubahHarga() {
tampilkanMenu();
int nomor = inputAngka("Pilih nomor menu yang ingin diubah harganya: ");
if (nomor >= 1 && nomor <= jumlahMenu) {
    System.out.println("Yakin ubah? (ya/tidak): ");

    String konfirmasi = input.nextLine();

    if (konfirmasi.equalsIgnoreCase("ya")) {
        int hargaBaru = inputAngka("Masukkan harga baru: ");

        daftarMenu[nomor - 1].harga = hargaBaru;

        System.out.println("Harga berhasil diubah!");

    } 
  
}  else {
        System.out.println("Menu tidak valid.");
    }
}

//hapus menu
static void hapusMenu() {
tampilkanMenu();
int nomor = inputAngka("Pilih nomor menu yang ingin dihapus: ");
if (nomor >= 1 && nomor <= jumlahMenu) {
    System.out.println("Yakin hapus? (ya/tidak): ");

    String konfirmasi = input.nextLine();

    if (konfirmasi.equalsIgnoreCase("ya")) {
        for (int i = nomor - 1; i < jumlahMenu - 1; i++) {
            daftarMenu[i] = daftarMenu[i + 1];
        }
        jumlahMenu--;
        System.out.println("Menu berhasil dihapus!");
    }
} else {
    System.out.println("Menu tidak valid.");
}
}

//validasi input angka
static int inputAngka(String pesan) {
    while (true) {

        try {  
            System.out.print(pesan);
        
            return Integer.parseInt(
                input.nextLine());

        } catch (Exception e) {
            System.out.println("Harus berupa angka.");
        }
    }
}
//Garis pemisah
static void garis() {
    System.out.println("====================================");
}
}