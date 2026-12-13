/*
 /*
 * Nama  : [Ananda Amalia Putri]
 * NPM   : [2410010406]
 */
package id.ac.uniska.pbo2.uts;

public class Barang {
    private String namaBarang;
    private String kategori;
    private int harga;
    private int jumlah;

    public Barang(String namaBarang, String kategori, int harga, int jumlah) {
        this.namaBarang = namaBarang;
        this.kategori = kategori;
        this.harga = harga;
        this.jumlah = jumlah;
    }

    public String getNamaBarang() {
        return namaBarang;
    }

    public String getKategori() {
        return kategori;
    }

    public int getHarga() {
        return harga;
    }

    public int getJumlah() {
        return jumlah;
    }

    public int getSubtotal() {
        return harga * jumlah;
    }
}

package id.ac.uniska.pbo2.p08.uts.b;

/**
 *
 * @author ASUS
 */
public class P08UtsB {

    public static void main(String[] args) {
        System.out.println("Hello World!");
    }
}
