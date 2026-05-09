# Dokumentasi Aplikasi Pemesanan Restoran Nusantara

## Tugas Praktik 1 - Pemrograman Berbasis Desktop (Java)

---

## 1. Deskripsi Aplikasi

Aplikasi **Restoran Nusantara** adalah program pemesanan makanan dan minuman berbasis console (CLI) yang dibuat menggunakan bahasa Java. Aplikasi ini memungkinkan pengguna untuk:
- Melihat daftar menu (Makanan & Minuman)
- Memesan menu dengan memasukkan **nomor** atau **nama** menu
- Memesan hingga maksimal **4 item** per transaksi
- Mendapatkan **diskon otomatis** berdasarkan total belanja
- Melihat **struk pembayaran** yang rinci

---

## 2. Struktur File

```
tugas_1_praktek-Pemrograman_Berbasis_Desktop/
├── Menu.java          # Class model untuk item menu
├── Main.java          # Class utama (program utama)
└── DOKUMENTASI.md     # Dokumentasi ini
```

### 2.1 Class `Menu` (Menu.java)

Class ini merepresentasikan satu item menu restoran.

| Atribut    | Tipe Data | Keterangan                              |
|------------|-----------|----------------------------------------|
| `nama`     | String    | Nama menu (contoh: "Nasi Goreng")      |
| `harga`    | double    | Harga menu dalam Rupiah                |
| `kategori` | String    | Kategori: "Makanan" atau "Minuman"     |

**Method yang tersedia:**
- `Menu(String nama, double harga, String kategori)` — Constructor
- `getNama()` / `setNama(String)` — Getter & Setter nama
- `getHarga()` / `setHarga(double)` — Getter & Setter harga
- `getKategori()` / `setKategori(String)` — Getter & Setter kategori

### 2.2 Class `Main` (Main.java)

Class utama yang berisi seluruh logika program.

| Method              | Keterangan                                                      |
|--------------------|-----------------------------------------------------------------|
| `tampilkanMenu()`  | Menampilkan daftar menu dikelompokkan per kategori              |
| `konversiInput()`  | Mengubah input nomor (1-8) menjadi nama menu (switch-case)     |
| `cariHarga()`      | Mencari harga menu berdasarkan nama (if-else if berantai)      |
| `cariKategori()`   | Mencari kategori menu berdasarkan nama (if-else if berantai)   |
| `main()`           | Method utama: pemesanan, perhitungan, dan cetak struk          |

---

## 3. Daftar Menu

### Makanan
| No | Nama Menu    | Harga        |
|----|-------------|-------------|
| 1  | Nasi Goreng  | Rp 35.000   |
| 2  | Mie Ayam     | Rp 30.000   |
| 3  | Soto Betawi  | Rp 40.000   |
| 4  | Ayam Bakar   | Rp 45.000   |

### Minuman
| No | Nama Menu     | Harga        |
|----|--------------|-------------|
| 5  | Es Teh Manis  | Rp 8.000    |
| 6  | Jus Alpukat   | Rp 15.000   |
| 7  | Es Jeruk      | Rp 10.000   |
| 8  | Kopi Susu     | Rp 18.000   |

---

## 4. Cara Menjalankan

### Prasyarat
- **JDK 21** atau lebih baru sudah terinstall
- `javac` dan `java` tersedia di PATH

### Langkah-langkah

```bash
# 1. Compile kedua file Java
javac Menu.java Main.java

# 2. Jalankan program
java Main
```

Jika menggunakan **NetBeans**:
1. Buat project baru → Java Application
2. Salin file `Menu.java` dan `Main.java` ke dalam project
3. Klik kanan `Main.java` → **Run File**

---

## 5. Alur Penggunaan Program

### Langkah 1: Melihat Menu
Saat program dijalankan, daftar menu akan ditampilkan otomatis:

```
  Selamat datang di Restoran Nusantara!
  =====================================

+==================================================+
|           DAFTAR MENU RESTORAN NUSANTARA        |
+==================================================+
|  >> MAKANAN                                     |
+--------------------------------------------------+
|  1. Nasi Goreng               Rp     35,000     |
|  2. Mie Ayam                  Rp     30,000     |
|  3. Soto Betawi               Rp     40,000     |
|  4. Ayam Bakar                Rp     45,000     |
+--------------------------------------------------+
|  >> MINUMAN                                     |
+--------------------------------------------------+
|  5. Es Teh Manis              Rp      8,000     |
|  6. Jus Alpukat               Rp     15,000     |
|  7. Es Jeruk                  Rp     10,000     |
|  8. Kopi Susu                 Rp     18,000     |
+==================================================+

  Petunjuk: Ketik NOMOR (1-8) atau NAMA menu.
  Maksimal pemesanan: 4 menu.
```

### Langkah 2: Memasukkan Pesanan

Pengguna bisa memasukkan pesanan dengan **2 cara**:

**Cara 1 — Menggunakan Nomor:**
```
--- Pesanan ke-1 ---
Masukkan nomor/nama menu: 1
Masukkan jumlah: 2
Pesan lagi? (Y/N): Y
```

**Cara 2 — Menggunakan Nama:**
```
--- Pesanan ke-1 ---
Masukkan nomor/nama menu: Nasi Goreng
Masukkan jumlah: 2
Pesan lagi? (Y/N): Y
```

> **Catatan:** Input nama menu tidak case-sensitive. "nasi goreng", "NASI GORENG", dan "Nasi Goreng" akan dikenali dengan benar.

### Langkah 3: Lanjut atau Selesai

Setelah setiap pesanan, program akan bertanya:
```
Pesan lagi? (Y/N):
```
- Ketik **Y** → Lanjut ke pesanan berikutnya (maks 4 pesanan)
- Ketik **N** → Langsung ke perhitungan dan cetak struk

### Langkah 4: Struk Pembayaran

Setelah semua pesanan dimasukkan, struk otomatis ditampilkan:

```
+==================================================+
|              STRUK PEMBAYARAN                   |
|           RESTORAN NUSANTARA                    |
+==================================================+
|  Item Pesanan:                                  |
+--------------------------------------------------+
|  Nasi Goreng        x2  @Rp   35,000 = Rp    70,000 |
|  Es Teh Manis       x1  @Rp    8,000 = Rp     8,000 |
+==================================================+
|  Subtotal                          Rp    78,000 |
|  Biaya Pelayanan                   Rp    20,000 |
|  Pajak (10%)                       Rp     9,800 |
+--------------------------------------------------+
|  Promo: Beli 1 Gratis 1: Es Teh Manis (hemat Rp 8,000) |
|  Potongan Diskon                  -Rp     8,000 |
+==================================================+
|  TOTAL AKHIR                       Rp    99,800 |
+==================================================+

  Terima kasih telah makan di Restoran Nusantara!
  Selamat menikmati hidangan Anda!
```

---

## 6. Sistem Biaya & Diskon

### 6.1 Komponen Biaya

| Komponen         | Nilai                              |
|------------------|------------------------------------|
| Subtotal         | Jumlah harga x jumlah per pesanan  |
| Biaya Pelayanan  | Rp 20.000 (tetap)                  |
| Pajak            | 10% dari (Subtotal + Biaya Pelayanan) |

### 6.2 Ketentuan Diskon (Nested If)

| Kondisi                           | Promo yang Didapat                                    |
|----------------------------------|------------------------------------------------------|
| Subtotal **> Rp 100.000**       | Diskon **10%** dari total keseluruhan                |
| Subtotal **> Rp 50.000** (dan <= 100.000) | **Beli 1 Gratis 1** untuk 1 minuman yang dipesan |
| Subtotal **<= Rp 50.000**       | Tidak ada promo                                      |

> **Catatan untuk promo Beli 1 Gratis 1:** Program akan mencari minuman pertama yang dipesan dan memotong harga 1 unit minuman tersebut. Jika tidak ada minuman dalam pesanan, promo tidak berlaku.

---

## 7. Konsep Pemrograman yang Diterapkan

### 7.1 Aturan Utama: TANPA PERULANGAN

Program ini **tidak menggunakan loop** (`for`, `while`, `do-while`, `forEach`, streams) sama sekali. Semua akses array dilakukan secara manual menggunakan indeks:

```java
// Contoh akses array manual (bukan loop)
daftarMenu[0], daftarMenu[1], daftarMenu[2], ... daftarMenu[7]
```

### 7.2 Struktur Keputusan yang Digunakan

| Struktur           | Penggunaan di Program                                       |
|--------------------|------------------------------------------------------------|
| `if`               | Validasi pesanan null, cek kategori, cek adanya minuman    |
| `if-else`          | Validasi menu ditemukan/tidak ditemukan                     |
| `if-else if`       | Mencari harga & kategori menu (8 kondisi berantai)         |
| `switch-case`      | Konversi input nomor (1-8) ke nama menu                    |
| `nested if`        | Blok pemesanan bertingkat & perhitungan diskon              |

### 7.3 Konsep OOP

| Konsep          | Implementasi                                        |
|----------------|---------------------------------------------------|
| Class & Object  | Class `Menu` sebagai blueprint, objek `daftarMenu[0]`-`daftarMenu[7]` |
| Encapsulation   | Atribut `private` + getter/setter di class `Menu`  |
| Constructor     | `Menu(nama, harga, kategori)` untuk inisialisasi   |
| Array of Objects| `Menu[] daftarMenu = new Menu[8]`                  |

### 7.4 Tipe Data & Variabel

| Tipe Data | Variabel                                          |
|-----------|--------------------------------------------------|
| `String`  | `nama`, `kategori`, `namaPesanan[]`, `inputMenu`  |
| `double`  | `harga`, `subtotal`, `pajak`, `diskon`, `totalAkhir` |
| `int`     | `jumlahPesanan[]`, `totalPesananAktif`            |
| `boolean` | `adaMinuman`                                      |

---

## 8. Contoh Skenario Penggunaan

### Skenario 1: Pesanan dengan Diskon 10%
- Pesan: Ayam Bakar x2 (Rp 90.000) + Kopi Susu x1 (Rp 18.000)
- Subtotal: Rp 108.000 (> Rp 100.000)
- **Promo: Diskon 10% dari total**

### Skenario 2: Pesanan dengan Beli 1 Gratis 1
- Pesan: Nasi Goreng x2 (Rp 70.000) + Es Teh Manis x1 (Rp 8.000)
- Subtotal: Rp 78.000 (> Rp 50.000 dan <= Rp 100.000)
- **Promo: Beli 1 Gratis 1 Es Teh Manis (hemat Rp 8.000)**

### Skenario 3: Tanpa Diskon
- Pesan: Mie Ayam x1 (Rp 30.000)
- Subtotal: Rp 30.000 (<= Rp 50.000)
- **Tidak ada promo**

---

## 9. Penanganan Error

| Situasi                  | Penanganan                                          |
|-------------------------|-----------------------------------------------------|
| Menu tidak ditemukan     | Tampilkan pesan error, pesanan di-set `null`        |
| Input nama salah ketik   | Program mencocokkan tanpa mempedulikan huruf besar/kecil (case-insensitive) |
| Pesanan kosong (null)    | Tidak dicetak di struk, tidak dihitung di subtotal  |

---

## 10. Batasan Program

1. Maksimal **4 pesanan** per transaksi
2. Jumlah menu tetap **8 item** (4 Makanan + 4 Minuman)
3. Data menu di-**hardcode** di dalam program
4. Input jumlah harus berupa **angka bulat** (integer)
5. Program berjalan **sekali jalan** (tidak ada menu utama yang berulang)
