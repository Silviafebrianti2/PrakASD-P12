import java.util.Scanner;

public class MainAntrianKemahasiswaan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan kapasitas maksimal antrian: ");
        int max = sc.nextInt();
        sc.nextLine();

        QueueLinkedList queue = new QueueLinkedList(max);

        int pilih;
        do {
            System.out.println("\n===== MENU ANTRIAN UNIT KEMAHASISWAAN =====");
            System.out.println("1. Cek Antrian Kosong");
            System.out.println("2. Cek Antrian Penuh");
            System.out.println("3. Kosongkan Antrian");
            System.out.println("4. Tambah Antrian (Enqueue)");
            System.out.println("5. Panggil Antrian (Dequeue)");
            System.out.println("6. Lihat Antrian Terdepan");
            System.out.println("7. Lihat Antrian Paling Akhir");
            System.out.println("8. Tampilkan Semua Antrian");
            System.out.println("9. Tampilkan Jumlah Mahasiswa yang Masih Mengantre");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilih = sc.nextInt();
            sc.nextLine();

            switch (pilih) {
                case 1:
                    if (queue.isEmpty()) {
                        System.out.println("Antrian masih kosong.");
                    } else {
                        System.out.println("Antrian tidak kosong.");
                    }
                    break;

                case 2:
                    if (queue.isFull()) {
                        System.out.println("Antrian penuh.");
                    } else {
                        System.out.println("Antrian belum penuh.");
                    }
                    break;

                case 3:
                    queue.clear();
                    break;

                case 4:
                    if (queue.isFull()) {
                        System.out.println("Antrian penuh! Tidak bisa menambah mahasiswa.");
                    } else {
                        System.out.println("=== Input Data Mahasiswa ===");
                        System.out.print("NIM      : ");
                        String nim = sc.nextLine();
                        System.out.print("Nama     : ");
                        String nama = sc.nextLine();
                        System.out.print("Prodi    : ");
                        String prodi = sc.nextLine();
                        System.out.print("Semester : ");
                        int semester = sc.nextInt();
                        sc.nextLine();

                        Mahasiswa mhs = new Mahasiswa(nim, nama, prodi, semester);
                        queue.enqueue(mhs);
                    }
                    break;

                case 5:
                    Mahasiswa keluar = queue.dequeue();
                    if (keluar != null) {
                        System.out.println("=== Mahasiswa Dipanggil ===");
                        keluar.tampil();
                    }
                    break;

                case 6:
                    queue.peekFront();
                    break;

                case 7:
                    queue.peekRear();
                    break;

                case 8:
                    queue.printQueue();
                    break;

                case 9:
                    queue.printSize();
                    break;

                case 0:
                    System.out.println("Program selesai. Terima kasih!");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }

        } while (pilih != 0);

        sc.close();
    }
}