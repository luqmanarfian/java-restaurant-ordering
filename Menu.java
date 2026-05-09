/**
 * Class Menu - Merepresentasikan satu item menu di restoran.
 * Class ini menyimpan informasi nama menu, harga, dan kategori (Makanan/Minuman).
 * Menerapkan konsep: class, object, atribut, constructor, getter/setter, tipe data, dan identifier.
 */
public class Menu {

    // === ATRIBUT (Variabel Instance) ===
    // Tipe data String untuk menyimpan nama menu
    private String nama;
    // Tipe data double untuk menyimpan harga menu (mendukung desimal)
    private double harga;
    // Tipe data String untuk menyimpan kategori: "Makanan" atau "Minuman"
    private String kategori;

    // === CONSTRUCTOR ===
    // Constructor dengan parameter untuk inisialisasi objek Menu secara langsung
    public Menu(String nama, double harga, String kategori) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }

    // === GETTER & SETTER ===

    // Getter untuk mendapatkan nama menu
    public String getNama() {
        return nama;
    }

    // Setter untuk mengubah nama menu
    public void setNama(String nama) {
        this.nama = nama;
    }

    // Getter untuk mendapatkan harga menu
    public double getHarga() {
        return harga;
    }

    // Setter untuk mengubah harga menu
    public void setHarga(double harga) {
        this.harga = harga;
    }

    // Getter untuk mendapatkan kategori menu
    public String getKategori() {
        return kategori;
    }

    // Setter untuk mengubah kategori menu
    public void setKategori(String kategori) {
        this.kategori = kategori;
    }
}
