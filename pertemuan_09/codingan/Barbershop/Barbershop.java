
import java.util.Scanner;

public class Barbershop {

    static void tampilkanDaftar(
            LayananBarber layanan1, LayananBarber layanan2,
            LayananBarber layanan3, LayananBarber layanan4,
            LayananBarber layanan5) {

        System.out.println("\n===== DAFTAR LAYANAN =====");
        System.out.println("1. " + layanan1.getNama() + " - Rp" + layanan1.getHarga());
        System.out.println("2. " + layanan2.getNama() + " - Rp" + layanan2.getHarga());
        System.out.println("3. " + layanan3.getNama() + " - Rp" + layanan3.getHarga());
        System.out.println("4. " + layanan4.getNama() + " - Rp" + layanan4.getHarga());
        System.out.println("5. " + layanan5.getNama() + " - Rp" + layanan5.getHarga());
    }

    static void tampilkanProduk(ProdukPerawatan[] produk) {
        System.out.println("\n===== PRODUK RAMBUT =====");
        System.out.println("0. Tidak beli produk");

        for (int i = 0; i < produk.length; i++) {
            System.out.println((i + 1) + ". " +
                    produk[i].getNama() + " - Rp" +
                    produk[i].getHarga());
        }
    }

    static long hitungDiskon(long subtotal) {
        if (subtotal >= 100000) {
            return subtotal * 10 / 100;
        }
        return 0;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        PotongRambut layanan1 = new PotongRambut("Cut Standar", 35000);
        PotongRambut layanan2 = new PotongRambut("Cut Premium", 50000);
        PerawatanRambut layanan3 = new PerawatanRambut("Perm", 150000);
        PerawatanRambut layanan4 = new PerawatanRambut("Coloring", 200000);
        PerawatanRambut layanan5 = new PerawatanRambut("Smoothing", 250000);

        ProdukPerawatan[] produk = {
            new ProdukPerawatan("Hair Powder", 45000),
            new ProdukPerawatan("Pomade", 55000),
            new ProdukPerawatan("Hair Tonic", 65000)
        };

        int menu;

        do {
            System.out.println("\n===== BARBERSHOP =====");
            System.out.println("1. Daftar layanan");
            System.out.println("2. Pesan layanan");
            System.out.println("3. Keluar");
            System.out.print("Pilih menu: ");
            menu = input.nextInt();

            switch (menu) {

                case 1:
                    tampilkanDaftar(
                            layanan1, layanan2, layanan3,
                            layanan4, layanan5);
                    break;

                case 2:
                    tampilkanDaftar(
                            layanan1, layanan2, layanan3,
                            layanan4, layanan5);

                    System.out.print("Pilih layanan: ");
                    int pilihan = input.nextInt();

                    LayananBarber dipilih;

                    if (pilihan == 1) {
                        dipilih = layanan1;
                    } else if (pilihan == 2) {
                        dipilih = layanan2;
                    } else if (pilihan == 3) {
                        dipilih = layanan3;
                    } else if (pilihan == 4) {
                        dipilih = layanan4;
                    } else if (pilihan == 5) {
                        dipilih = layanan5;
                    } else {
                        System.out.println("Pilihan tidak valid.");
                        break;
                    }

                    input.nextLine();

                    System.out.print("Nama pelanggan: ");
                    String nama = input.nextLine();

                    System.out.print("Nomor HP: ");
                    String nomorHp = input.nextLine();

                    Pelanggan pelanggan = new Pelanggan(nama, nomorHp);

                    System.out.print("Jumlah orang: ");
                    int jumlah = input.nextInt();

                    if (jumlah <= 0) {
                        System.out.println("Jumlah harus lebih dari 0.");
                        break;
                    }

                    long subtotal = dipilih.hitungTotal(jumlah);
                    long diskon = hitungDiskon(subtotal);

                    // Fitur baru: menawarkan produk rambut
                    tampilkanProduk(produk);

                    System.out.print("Pilih produk: ");
                    int pilihProduk = input.nextInt();

                    if (pilihProduk < 0 || pilihProduk > produk.length) {
                        System.out.println("Produk tidak valid.");
                        break;
                    }

                    String namaProduk = "Tidak ada";
                    int hargaProduk = 0;

                    if (pilihProduk > 0) {
                        ProdukPerawatan barang = produk[pilihProduk - 1];
                        namaProduk = barang.getNama();
                        hargaProduk = barang.getHarga();
                    }

                    long totalBayar = subtotal + hargaProduk - diskon;

                    System.out.println("\n===== DETAIL PEMESANAN =====");
                    System.out.println("Nama        : " + pelanggan.getNama());
                    System.out.println("Nomor HP    : " + pelanggan.getNomorHp());
                    System.out.println("Layanan     : " + dipilih.getNama());
                    System.out.println("Kategori    : " + dipilih.getKategori());
                    System.out.println("Harga/orang : Rp" + dipilih.getHarga());
                    System.out.println("Jumlah orang: " + jumlah);
                    System.out.println("Subtotal    : Rp" + subtotal);
                    System.out.println("Diskon 10%  : Rp" + diskon);
                    System.out.println("Produk      : " + namaProduk);
                    System.out.println("Harga produk: Rp" + hargaProduk);
                    System.out.println("---------------------------");
                    System.out.println("Total bayar : Rp" + totalBayar);
                    break;

                case 3:
                    System.out.println("Terima kasih.");
                    break;

                default:
                    System.out.println("Menu tidak valid.");
            }

        } while (menu != 3);

        input.close();
    }
}
