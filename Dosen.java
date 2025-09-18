// class Dosen yang berisi atribut nip, nama
public class Dosen {
    private String nip;
    private String nama;

    //constructor
    public Dosen(String nip, String nama) {
        this.nip = nip;
        this.nama = nama;
    }

    // getter untuk masing-masing atribut
    public String getNip() {
        return nip;
    }

    public String getNama() {
        return nama;
    }

    // method untuk menampilkan informasi ringkas dosen
    public String getInfo() {
        return nama + " (" + nip + ")";
    }
}
