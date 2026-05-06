package Pertemuan12;
public class Mahasiswa26 {
    String nim;
    String nama;
    String kelas;
    double ipk;

    // Construktor kosong
    public Mahasiswa26() {
    }

    // Construktor berparameter
    public Mahasiswa26(String nm, String name, String kls, double ip) {
        nim = nm;
        nama = name;
        kelas = kls;
        ipk = ip;
    }
    // Method tampil informasi
    public void tampilInformasi() {
        System.out.println("NIM : " + nim);
        System.out.println("Nama : " + nama);
        System.out.println("Kelas : " + kelas);
        System.out.println("IPK : " + ipk);
    }
}
    
