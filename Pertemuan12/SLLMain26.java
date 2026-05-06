package Pertemuan12;
import java.util.Scanner;
public class SLLMain26 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SingleLinkedListMahasiswa26 sll = new SingleLinkedListMahasiswa26();

        System.out.print("Masukkan jumlah mahasiswa: ");
        int jumlah = sc.nextInt();
        sc.nextLine();

        System.out.println("data index 1 : ");
        sll.getData(1);

        System.out.println("data mahasiswa an Bimon berada pada index : " + sll.indexOf("bimon"));
        System.out.println();

        sll.removeFirst();
        sll.removeLast();
        sll.print();
        sll.removeAt(0);
        sll.print();

        for (int i = 0; i < jumlah; i++) {
            System.out.println("Data Mahasiswa ke-" + (i + 1));

            System.out.print("Nama   : ");
            String nama = sc.nextLine();

            System.out.print("NIM    : ");
            String nim = sc.nextLine();

            System.out.print("Kelas  : ");
            String kelas = sc.nextLine();

            System.out.print("IPK    : ");
            double ipk = sc.nextDouble();
            sc.nextLine();

            Mahasiswa26 mhs = new Mahasiswa26(nama, nim, kelas, ipk);

            sll.addLast(mhs);

            System.out.println("\nData setelah ditambahkan:");
            sll.print();
        }

        sc.close();
    }
}