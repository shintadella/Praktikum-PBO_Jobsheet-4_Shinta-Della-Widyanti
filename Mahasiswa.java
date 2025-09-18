import java.util.ArrayList;

// class mahaiswa berisi atribut nim, nama
public class Mahasiswa {
    private String nim;
    private String nama;
    private ArrayList<MataKuliah> krsList;  

    //constructor
    public Mahasiswa(String nim, String nama) {
        this.nim = nim;
        this.nama = nama;
        this.krsList = new ArrayList<>();  
    }

    public void tambahKRS(MataKuliah mk) { // Method untuk menambahkan mata kuliah ke KRS mahasiswa
        krsList.add(mk);
    }

    // Method untuk menampilkan informasi lengkap mahasiswa dan KRS yang diambil
    public String getInfo() {
        String info = "";
        info += "NIM   : " + nim + "\n";
        info += "Nama  : " + nama + "\n";
        if (!krsList.isEmpty()) {
            info += "KRS:\n";
            for (MataKuliah mk : krsList) {
                info += "\t" + mk.getInfo() + "\n";
            }
        } else {
            info += "Belum mengambil mata kuliah.\n";
        }
        return info;
    }
}
