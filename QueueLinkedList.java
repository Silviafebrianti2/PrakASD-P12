public class QueueLinkedList {
    Node front, rear;
    int size;
    int max;

    public QueueLinkedList(int max) {
        this.max = max;
        this.front = null;
        this.rear = null;
        this.size = 0;
    }

    public boolean isEmpty() {
        return front == null;
    }

    public boolean isFull() {
        return size == max;
    }

    public void clear() {
        front = null;
        rear = null;
        size = 0;
        System.out.println("Antrian berhasil dikosongkan!");
    }

    public void enqueue(Mahasiswa mhs) {
        if (isFull()) {
            System.out.println("Antrian penuh! Tidak bisa menambah mahasiswa.");
            return;
        }

        Node newNode = new Node(mhs);

        if (isEmpty()) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }

        size++;
        System.out.println("Mahasiswa berhasil masuk antrian!");
    }

    public Mahasiswa dequeue() {
        if (isEmpty()) {
            System.out.println("Antrian kosong! Tidak ada yang dipanggil.");
            return null;
        }

        Mahasiswa mhs = front.data;
        front = front.next;
        size--;

        if (front == null) {
            rear = null;
        }

        return mhs;
    }

    public void peekFront() {
        if (isEmpty()) {
            System.out.println("Antrian kosong!");
        } else {
            System.out.println("=== Mahasiswa Terdepan ===");
            front.data.tampil();
        }
    }

    public void peekRear() {
        if (isEmpty()) {
            System.out.println("Antrian kosong!");
        } else {
            System.out.println("=== Mahasiswa Paling Akhir ===");
            rear.data.tampil();
        }
    }

    public void printQueue() {
        if (isEmpty()) {
            System.out.println("Antrian kosong!");
            return;
        }

        System.out.println("=== Daftar Antrian Mahasiswa ===");
        Node temp = front;
        int no = 1;

        while (temp != null) {
            System.out.println("Antrian ke-" + no);
            temp.data.tampil();
            System.out.println("----------------------");
            temp = temp.next;
            no++;
        }
    }

    public void printSize() {
        System.out.println("Jumlah mahasiswa dalam antrian: " + size);
    }
}