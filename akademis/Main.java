package akademis;

import akademis.Mahasiswa;
import akademis.MataKuliah;

public class Main {
    public static void main(String[] args) {
        // Poin 3: Buat object mahasiswa dengan data masing-masing (isi data kamu)
        Mahasiswa mhs = new Mahasiswa("2410020037", "Yufa Azera", 3.85, 4);
        
        // Poin 5: Buat object MataKuliah dengan isi bebas
        MataKuliah mk = new MataKuliah("MK001", "Pemrograman Berbasis Objek");

        // Menampilkan hasil
        mhs.tampilkanData();
        mk.tampilkanMK();
    }
}