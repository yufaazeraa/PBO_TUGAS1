package akademis; // Kita satukan di package akademis sesuai instruksi poin 4

public class Mahasiswa {
    String npm;
    String nama;
    double ipk;
    int semester;

    // Constructor untuk mengisi data masing-masing
    public Mahasiswa(String npm, String nama, double ipk, int semester) {
        this.npm = npm;
        this.nama = nama;
        this.ipk = ipk;
        this.semester = semester;
    }

    public void tampilkanData() {
        System.out.println("--- Data Mahasiswa ---");
        System.out.println("NPM      : " + npm);
        System.out.println("Nama     : " + nama);
        System.out.println("IPK      : " + ipk);
        System.out.println("Semester : " + semester);
    }
}