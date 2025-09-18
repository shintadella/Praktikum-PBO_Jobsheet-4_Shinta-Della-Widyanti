// class Matakuliah
public class MataKuliah {
    private String kodeMK;
    private String namaMK;
    private int sks;
    private Dosen dosen; 

    //constructor
    public MataKuliah(String kodeMK, String namaMK, int sks, Dosen dosen) {
        this.kodeMK = kodeMK;
        this.namaMK = namaMK;
        this.sks = sks;
        this.dosen = dosen;
    }

    // getter untuk masing-masing atribut
    public String getKodeMK() {
        return kodeMK;
    }

    public String getNamaMK() {
        return namaMK;
    }

    public int getSks() {
        return sks;
    }

    public Dosen getDosen() {
        return dosen;
    }

    // method untuk menampilkan informasi lengkap mata kuliah + dosennya
    public String getInfo() {
        return namaMK + " (" + kodeMK + ", " + sks + " SKS), Dosen: " + dosen.getInfo();
    }
}
