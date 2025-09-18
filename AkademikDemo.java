// class AkademikDemo
public class AkademikDemo {
    public static void main(String[] args) {
        Dosen dosen1 = new Dosen("D001", "Dr. Andi"); // Membuat objek dosen
        Dosen dosen2 = new Dosen("D002", "Dr. Budi");

         // Membuat objek mata kuliah beserta dosennya
        MataKuliah mk1 = new MataKuliah("MK001", "Pemrograman Web", 3, dosen1);
        MataKuliah mk2 = new MataKuliah("MK002", "Basis Data", 2, dosen2);

        // Membuat mahasiswa pertama dan menambahkan KRS
        Mahasiswa mhs1 = new Mahasiswa("2251001", "Shinta");
        mhs1.tambahKRS(mk1);
        mhs1.tambahKRS(mk2);

        System.out.println(mhs1.getInfo()); // Menampilkan informasi mahasiswa pertama

         // Membuat mahasiswa kedua tanpa mengambil KRS
        Mahasiswa mhs2 = new Mahasiswa("2251002", "Della");
        System.out.println(mhs2.getInfo());
    }
}
