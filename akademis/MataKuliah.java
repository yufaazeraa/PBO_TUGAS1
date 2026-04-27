package akademis;

public class MataKuliah {
    String kodeMk;
    String namaMk;

    // Constructor
    public MataKuliah(String kodeMk, String namaMk) {
        this.kodeMk = kodeMk;
        this.namaMk = namaMk;
    }

    public void tampilkanMK() {
        System.out.println("\n--- Data Mata Kuliah ---");
        System.out.println("Kode MK : " + kodeMk);
        System.out.println("Nama MK : " + namaMk);
    }
}