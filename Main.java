import java.util.Scanner;

/**
 * Class Main - Program utama aplikasi pemesanan restoran sederhana.
 * 
 * ATURAN IMPLEMENTASI:
 * - TIDAK menggunakan perulangan (for, while, do-while, forEach, streams).
 * - Semua akses array dilakukan secara manual menggunakan indeks.
 * - Menggunakan struktur keputusan: if, if-else, if-else if, switch-case, nested if.
 */
public class Main {

    // === METHOD MENAMPILKAN MENU ===
    // Menampilkan menu dikelompokkan berdasarkan kategori, akses indeks manual
    public static void tampilkanMenu(Menu[] daftarMenu) {
        System.out.println("+==================================================+");
        System.out.println("|           DAFTAR MENU RESTORAN NUSANTARA        |");
        System.out.println("+==================================================+");
        System.out.println("|  >> MAKANAN                                     |");
        System.out.println("+--------------------------------------------------+");

        // Akses indeks 0-3 secara manual untuk kategori Makanan
        if (daftarMenu[0].getKategori().equals("Makanan")) {
            System.out.printf("|  1. %-25s Rp %,10.0f  |%n", daftarMenu[0].getNama(), daftarMenu[0].getHarga());
        }
        if (daftarMenu[1].getKategori().equals("Makanan")) {
            System.out.printf("|  2. %-25s Rp %,10.0f  |%n", daftarMenu[1].getNama(), daftarMenu[1].getHarga());
        }
        if (daftarMenu[2].getKategori().equals("Makanan")) {
            System.out.printf("|  3. %-25s Rp %,10.0f  |%n", daftarMenu[2].getNama(), daftarMenu[2].getHarga());
        }
        if (daftarMenu[3].getKategori().equals("Makanan")) {
            System.out.printf("|  4. %-25s Rp %,10.0f  |%n", daftarMenu[3].getNama(), daftarMenu[3].getHarga());
        }

        System.out.println("+--------------------------------------------------+");
        System.out.println("|  >> MINUMAN                                     |");
        System.out.println("+--------------------------------------------------+");

        // Akses indeks 4-7 secara manual untuk kategori Minuman
        if (daftarMenu[4].getKategori().equals("Minuman")) {
            System.out.printf("|  5. %-25s Rp %,10.0f  |%n", daftarMenu[4].getNama(), daftarMenu[4].getHarga());
        }
        if (daftarMenu[5].getKategori().equals("Minuman")) {
            System.out.printf("|  6. %-25s Rp %,10.0f  |%n", daftarMenu[5].getNama(), daftarMenu[5].getHarga());
        }
        if (daftarMenu[6].getKategori().equals("Minuman")) {
            System.out.printf("|  7. %-25s Rp %,10.0f  |%n", daftarMenu[6].getNama(), daftarMenu[6].getHarga());
        }
        if (daftarMenu[7].getKategori().equals("Minuman")) {
            System.out.printf("|  8. %-25s Rp %,10.0f  |%n", daftarMenu[7].getNama(), daftarMenu[7].getHarga());
        }

        System.out.println("+==================================================+");
    }

    // === METHOD KONVERSI INPUT KE NAMA MENU ===
    // Menggunakan switch-case untuk mengubah input nomor (1-8) menjadi nama menu.
    // Jika input bukan angka 1-8, kembalikan input apa adanya (dianggap nama menu).
    public static String konversiInput(Menu[] daftarMenu, String input) {
        // Switch-case untuk mencocokkan nomor menu ke nama menu di array
        switch (input.trim()) {
            case "1":
                return daftarMenu[0].getNama(); // Nomor 1 = menu indeks 0
            case "2":
                return daftarMenu[1].getNama(); // Nomor 2 = menu indeks 1
            case "3":
                return daftarMenu[2].getNama(); // Nomor 3 = menu indeks 2
            case "4":
                return daftarMenu[3].getNama(); // Nomor 4 = menu indeks 3
            case "5":
                return daftarMenu[4].getNama(); // Nomor 5 = menu indeks 4
            case "6":
                return daftarMenu[5].getNama(); // Nomor 6 = menu indeks 5
            case "7":
                return daftarMenu[6].getNama(); // Nomor 7 = menu indeks 6
            case "8":
                return daftarMenu[7].getNama(); // Nomor 8 = menu indeks 7
            default:
                // Jika bukan angka 1-8, kembalikan input asli (mungkin nama menu)
                return input.trim();
        }
    }

    // === METHOD MENCARI HARGA BERDASARKAN NAMA ===
    // Menggunakan if-else if berantai (8 kondisi) untuk mencocokkan nama menu
    public static double cariHarga(Menu[] daftarMenu, String namaMenu) {
        if (namaMenu.equalsIgnoreCase(daftarMenu[0].getNama())) {
            return daftarMenu[0].getHarga();
        } else if (namaMenu.equalsIgnoreCase(daftarMenu[1].getNama())) {
            return daftarMenu[1].getHarga();
        } else if (namaMenu.equalsIgnoreCase(daftarMenu[2].getNama())) {
            return daftarMenu[2].getHarga();
        } else if (namaMenu.equalsIgnoreCase(daftarMenu[3].getNama())) {
            return daftarMenu[3].getHarga();
        } else if (namaMenu.equalsIgnoreCase(daftarMenu[4].getNama())) {
            return daftarMenu[4].getHarga();
        } else if (namaMenu.equalsIgnoreCase(daftarMenu[5].getNama())) {
            return daftarMenu[5].getHarga();
        } else if (namaMenu.equalsIgnoreCase(daftarMenu[6].getNama())) {
            return daftarMenu[6].getHarga();
        } else if (namaMenu.equalsIgnoreCase(daftarMenu[7].getNama())) {
            return daftarMenu[7].getHarga();
        } else {
            return -1; // Menu tidak ditemukan
        }
    }

    // === METHOD MENCARI KATEGORI BERDASARKAN NAMA ===
    // Menggunakan if-else if berantai untuk mengembalikan kategori menu
    public static String cariKategori(Menu[] daftarMenu, String namaMenu) {
        if (namaMenu.equalsIgnoreCase(daftarMenu[0].getNama())) {
            return daftarMenu[0].getKategori();
        } else if (namaMenu.equalsIgnoreCase(daftarMenu[1].getNama())) {
            return daftarMenu[1].getKategori();
        } else if (namaMenu.equalsIgnoreCase(daftarMenu[2].getNama())) {
            return daftarMenu[2].getKategori();
        } else if (namaMenu.equalsIgnoreCase(daftarMenu[3].getNama())) {
            return daftarMenu[3].getKategori();
        } else if (namaMenu.equalsIgnoreCase(daftarMenu[4].getNama())) {
            return daftarMenu[4].getKategori();
        } else if (namaMenu.equalsIgnoreCase(daftarMenu[5].getNama())) {
            return daftarMenu[5].getKategori();
        } else if (namaMenu.equalsIgnoreCase(daftarMenu[6].getNama())) {
            return daftarMenu[6].getKategori();
        } else if (namaMenu.equalsIgnoreCase(daftarMenu[7].getNama())) {
            return daftarMenu[7].getKategori();
        } else {
            return "Tidak Ditemukan";
        }
    }

    // === METHOD UTAMA ===
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Inisialisasi array of objects Menu (8 elemen, hardcoded)
        Menu[] daftarMenu = new Menu[8];

        // 4 Makanan (indeks 0-3)
        daftarMenu[0] = new Menu("Nasi Goreng", 35000, "Makanan");
        daftarMenu[1] = new Menu("Mie Ayam", 30000, "Makanan");
        daftarMenu[2] = new Menu("Soto Betawi", 40000, "Makanan");
        daftarMenu[3] = new Menu("Ayam Bakar", 45000, "Makanan");

        // 4 Minuman (indeks 4-7)
        daftarMenu[4] = new Menu("Es Teh Manis", 8000, "Minuman");
        daftarMenu[5] = new Menu("Jus Alpukat", 15000, "Minuman");
        daftarMenu[6] = new Menu("Es Jeruk", 10000, "Minuman");
        daftarMenu[7] = new Menu("Kopi Susu", 18000, "Minuman");

        // Tampilkan selamat datang dan daftar menu
        System.out.println("\n  Selamat datang di Restoran Nusantara!");
        System.out.println("  =====================================\n");
        tampilkanMenu(daftarMenu);
        System.out.println("\n  Petunjuk: Ketik NOMOR (1-8) atau NAMA menu.");
        System.out.println("  Maksimal pemesanan: 4 menu.\n");

        // Variabel penyimpan pesanan (maks 4)
        String[] namaPesanan = new String[4];
        int[] jumlahPesanan = new int[4];
        double[] hargaPesanan = new double[4];
        String[] kategoriPesanan = new String[4];
        int totalPesananAktif = 0;
        String lanjut;
        String inputMenu; // variabel untuk menampung input mentah dari user

        // ================================================================
        // PESANAN KE-1 (wajib)
        // ================================================================
        System.out.println("--- Pesanan ke-1 ---");
        System.out.print("Masukkan nomor/nama menu: ");
        inputMenu = scanner.nextLine();
        // Konversi input: jika angka 1-8 diubah jadi nama, jika nama tetap nama
        namaPesanan[0] = konversiInput(daftarMenu, inputMenu);

        hargaPesanan[0] = cariHarga(daftarMenu, namaPesanan[0]);
        if (hargaPesanan[0] == -1) {
            System.out.println("Menu \"" + inputMenu + "\" tidak ditemukan!");
            namaPesanan[0] = null;
        } else {
            System.out.print("Masukkan jumlah: ");
            jumlahPesanan[0] = Integer.parseInt(scanner.nextLine());
            kategoriPesanan[0] = cariKategori(daftarMenu, namaPesanan[0]);
            totalPesananAktif = 1;
        }

        System.out.print("Pesan lagi? (Y/N): ");
        lanjut = scanner.nextLine();

        // ================================================================
        // PESANAN KE-2 (jika user menjawab Y)
        // ================================================================
        if (lanjut.equalsIgnoreCase("Y")) {
            System.out.println("\n--- Pesanan ke-2 ---");
            System.out.print("Masukkan nomor/nama menu: ");
            inputMenu = scanner.nextLine();
            namaPesanan[1] = konversiInput(daftarMenu, inputMenu);

            hargaPesanan[1] = cariHarga(daftarMenu, namaPesanan[1]);
            if (hargaPesanan[1] == -1) {
                System.out.println("Menu \"" + inputMenu + "\" tidak ditemukan!");
                namaPesanan[1] = null;
            } else {
                System.out.print("Masukkan jumlah: ");
                jumlahPesanan[1] = Integer.parseInt(scanner.nextLine());
                kategoriPesanan[1] = cariKategori(daftarMenu, namaPesanan[1]);
                totalPesananAktif = 2;
            }

            System.out.print("Pesan lagi? (Y/N): ");
            lanjut = scanner.nextLine();

            // ============================================================
            // PESANAN KE-3 (nested if)
            // ============================================================
            if (lanjut.equalsIgnoreCase("Y")) {
                System.out.println("\n--- Pesanan ke-3 ---");
                System.out.print("Masukkan nomor/nama menu: ");
                inputMenu = scanner.nextLine();
                namaPesanan[2] = konversiInput(daftarMenu, inputMenu);

                hargaPesanan[2] = cariHarga(daftarMenu, namaPesanan[2]);
                if (hargaPesanan[2] == -1) {
                    System.out.println("Menu \"" + inputMenu + "\" tidak ditemukan!");
                    namaPesanan[2] = null;
                } else {
                    System.out.print("Masukkan jumlah: ");
                    jumlahPesanan[2] = Integer.parseInt(scanner.nextLine());
                    kategoriPesanan[2] = cariKategori(daftarMenu, namaPesanan[2]);
                    totalPesananAktif = 3;
                }

                System.out.print("Pesan lagi? (Y/N): ");
                lanjut = scanner.nextLine();

                // ========================================================
                // PESANAN KE-4 (nested if terdalam, pesanan terakhir)
                // ========================================================
                if (lanjut.equalsIgnoreCase("Y")) {
                    System.out.println("\n--- Pesanan ke-4 (Terakhir) ---");
                    System.out.print("Masukkan nomor/nama menu: ");
                    inputMenu = scanner.nextLine();
                    namaPesanan[3] = konversiInput(daftarMenu, inputMenu);

                    hargaPesanan[3] = cariHarga(daftarMenu, namaPesanan[3]);
                    if (hargaPesanan[3] == -1) {
                        System.out.println("Menu \"" + inputMenu + "\" tidak ditemukan!");
                        namaPesanan[3] = null;
                    } else {
                        System.out.print("Masukkan jumlah: ");
                        jumlahPesanan[3] = Integer.parseInt(scanner.nextLine());
                        kategoriPesanan[3] = cariKategori(daftarMenu, namaPesanan[3]);
                        totalPesananAktif = 4;
                    }
                }
            }
        }

        // ================================================================
        // PERHITUNGAN BIAYA (akses indeks manual, tanpa loop)
        // ================================================================
        double subtotal = 0;

        // Hitung subtotal dari setiap pesanan yang valid (tidak null)
        if (namaPesanan[0] != null) {
            subtotal = subtotal + (hargaPesanan[0] * jumlahPesanan[0]);
        }
        if (namaPesanan[1] != null) {
            subtotal = subtotal + (hargaPesanan[1] * jumlahPesanan[1]);
        }
        if (namaPesanan[2] != null) {
            subtotal = subtotal + (hargaPesanan[2] * jumlahPesanan[2]);
        }
        if (namaPesanan[3] != null) {
            subtotal = subtotal + (hargaPesanan[3] * jumlahPesanan[3]);
        }

        double biayaPelayanan = 20000;  // Biaya pelayanan tetap Rp 20.000
        double pajak = (subtotal + biayaPelayanan) * 0.10; // Pajak 10%
        double totalSebelumDiskon = subtotal + biayaPelayanan + pajak;

        // ================================================================
        // CEK DISKON - Nested If untuk menentukan promo
        // ================================================================
        double diskon = 0;
        String infoPromo = "Tidak ada promo";

        if (subtotal > 100000) {
            // KONDISI 1: subtotal > Rp 100.000 → diskon 10% dari total
            diskon = totalSebelumDiskon * 0.10;
            infoPromo = "Diskon 10% (Subtotal > Rp 100.000)";
        } else {
            // Nested if: cek apakah subtotal > Rp 50.000
            if (subtotal > 50000) {
                // KONDISI 2: subtotal > 50.000 & <= 100.000 → Beli 1 Gratis 1 minuman
                boolean adaMinuman = false;

                // Cari minuman pertama di pesanan secara manual (indeks 0-3)
                if (!adaMinuman && namaPesanan[0] != null && kategoriPesanan[0] != null) {
                    if (kategoriPesanan[0].equals("Minuman")) {
                        diskon = hargaPesanan[0];
                        infoPromo = "Beli 1 Gratis 1: " + namaPesanan[0] + " (hemat Rp " + String.format("%,.0f", diskon) + ")";
                        adaMinuman = true;
                    }
                }
                if (!adaMinuman && namaPesanan[1] != null && kategoriPesanan[1] != null) {
                    if (kategoriPesanan[1].equals("Minuman")) {
                        diskon = hargaPesanan[1];
                        infoPromo = "Beli 1 Gratis 1: " + namaPesanan[1] + " (hemat Rp " + String.format("%,.0f", diskon) + ")";
                        adaMinuman = true;
                    }
                }
                if (!adaMinuman && namaPesanan[2] != null && kategoriPesanan[2] != null) {
                    if (kategoriPesanan[2].equals("Minuman")) {
                        diskon = hargaPesanan[2];
                        infoPromo = "Beli 1 Gratis 1: " + namaPesanan[2] + " (hemat Rp " + String.format("%,.0f", diskon) + ")";
                        adaMinuman = true;
                    }
                }
                if (!adaMinuman && namaPesanan[3] != null && kategoriPesanan[3] != null) {
                    if (kategoriPesanan[3].equals("Minuman")) {
                        diskon = hargaPesanan[3];
                        infoPromo = "Beli 1 Gratis 1: " + namaPesanan[3] + " (hemat Rp " + String.format("%,.0f", diskon) + ")";
                        adaMinuman = true;
                    }
                }

                if (!adaMinuman) {
                    infoPromo = "Subtotal memenuhi syarat, tapi tidak ada minuman yang dipesan.";
                }
            }
        }

        double totalAkhir = totalSebelumDiskon - diskon;

        // ================================================================
        // MENCETAK STRUK (hanya cetak pesanan yang valid / tidak null)
        // ================================================================
        System.out.println("\n+==================================================+");
        System.out.println("|              STRUK PEMBAYARAN                   |");
        System.out.println("|           RESTORAN NUSANTARA                    |");
        System.out.println("+==================================================+");
        System.out.println("|  Item Pesanan:                                  |");
        System.out.println("+--------------------------------------------------+");

        if (namaPesanan[0] != null) {
            System.out.printf("|  %-18s x%d  @Rp %,8.0f = Rp %,9.0f |%n",
                    namaPesanan[0], jumlahPesanan[0], hargaPesanan[0], hargaPesanan[0] * jumlahPesanan[0]);
        }
        if (namaPesanan[1] != null) {
            System.out.printf("|  %-18s x%d  @Rp %,8.0f = Rp %,9.0f |%n",
                    namaPesanan[1], jumlahPesanan[1], hargaPesanan[1], hargaPesanan[1] * jumlahPesanan[1]);
        }
        if (namaPesanan[2] != null) {
            System.out.printf("|  %-18s x%d  @Rp %,8.0f = Rp %,9.0f |%n",
                    namaPesanan[2], jumlahPesanan[2], hargaPesanan[2], hargaPesanan[2] * jumlahPesanan[2]);
        }
        if (namaPesanan[3] != null) {
            System.out.printf("|  %-18s x%d  @Rp %,8.0f = Rp %,9.0f |%n",
                    namaPesanan[3], jumlahPesanan[3], hargaPesanan[3], hargaPesanan[3] * jumlahPesanan[3]);
        }

        System.out.println("+==================================================+");
        System.out.printf("|  Subtotal                          Rp %,9.0f |%n", subtotal);
        System.out.printf("|  Biaya Pelayanan                   Rp %,9.0f |%n", biayaPelayanan);
        System.out.printf("|  Pajak (10%%)                       Rp %,9.0f |%n", pajak);
        System.out.println("+--------------------------------------------------+");

        if (diskon > 0) {
            System.out.printf("|  Promo: %-40s |%n", infoPromo);
            System.out.printf("|  Potongan Diskon                  -Rp %,9.0f |%n", diskon);
        } else {
            System.out.printf("|  Promo: %-40s |%n", infoPromo);
        }

        System.out.println("+==================================================+");
        System.out.printf("|  TOTAL AKHIR                       Rp %,9.0f |%n", totalAkhir);
        System.out.println("+==================================================+");
        System.out.println("\n  Terima kasih telah makan di Restoran Nusantara!");
        System.out.println("  Selamat menikmati hidangan Anda!\n");

        scanner.close();
    }
}
