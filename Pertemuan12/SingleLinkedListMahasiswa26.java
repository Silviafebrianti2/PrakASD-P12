package Pertemuan12;

public class SingleLinkedListMahasiswa26 {
    Node26 head;
    Node26 tail;

    public boolean isEmpty() {
        return (head == null);
    }

    public void print() {
        if (!isEmpty()) {
            Node26 tmp = head;
            System.out.println("Isi Linked List:");

            while (tmp != null) {
                tmp.data.tampilInformasi();
                tmp = tmp.next;
            }
            System.out.println("--------------------");
        } else {
            System.out.println("Linked list kosong");
        }
    }

    public void addFirst(Mahasiswa26 input) {
        Node26 ndInput = new Node26(input, null);

        if (isEmpty()) {
            head = ndInput;
            tail = ndInput;
        } else {
            ndInput.next = head;
            head = ndInput;
        }
    }

    public void addLast(Mahasiswa26 input) {
        Node26 ndInput = new Node26(input, null);

        if (isEmpty()) {
            head = ndInput;
            tail = ndInput;
        } else {
            tail.next = ndInput;
            tail = ndInput;
        }
    }

    public void insertAfter(String key, Mahasiswa26 input) {
        Node26 temp = head;

        while (temp != null) {
            if (temp.data.nama.equalsIgnoreCase(key)) {
                Node26 ndInput = new Node26(input, temp.next);
                temp.next = ndInput;

                if (ndInput.next == null) {
                    tail = ndInput;
                }
                return;
            }
            temp = temp.next;
        }

        System.out.println("Data dengan nama " + key + " tidak ditemukan");
    }
    public void insertAt(int index, Mahasiswa26 input) {
        if (index < 0) {
            System.out.println("Index salah!");
            return;
        }
        if (index == 0) {
            addFirst(input);
            return;
        }
        Node26 temp = head;
        for (int i = 0; i < index - 1; i++) {
            if (temp == null) {
                System.out.println("Index melebihi jumlah node!");
                return;
            }
            temp = temp.next;
        }
        if (temp == null) {
            System.out.println("Index melebihi jumlah node!");
            return;
        }
        Node26 ndInput = new Node26(input, temp.next);
        temp.next = ndInput;

        if (ndInput.next == null) {
            tail = ndInput;
        }
    }
    public void getData(int index) {
        Node26 tmp = head;
        for (int i = 0; i < index; i++) {
            tmp = tmp.next;
        }
        tmp.data.tampilInformasi();
    }
    public int indexOf(String key) {
        Node26 tmp = head;
        int index = 0;
        while (tmp != null && !tmp.data.nama.equalsIgnoreCase(key)) {
            tmp = tmp.next;
            index++;
        }
        if (tmp == null) {
            return -1;
        } else {
            return index;
        }
    }
    public void removeFirst() {
        if (isEmpty()) {
            System.out.println("Linked list masih kosong, tidak dapat dihapus!");
        } else if (head == tail) {
            head = tail = null;
        } else {
            head = head.next;
        }
    }
    public void removeLast() {
        if (isEmpty()) {
            System.out.println("Linked list masih kosong, tidak dapat dihapus!");
        } else if (head == tail) {
            head = tail = null;
        } else {
            Node26 temp = head;
            while (temp.next != tail) {
                temp = temp.next;
            }
            temp.next = null;
            tail = temp;
        }
    }
    public void remove(String key) {
        if (isEmpty()) {
            System.out.println("Linked list masih kosong, tidak dapat dihapus!");
        } else {
            Node26 temp = head;
            while (temp != null) {
                if ((temp.data.nama.equalsIgnoreCase(key)) && (temp == head)) {
                    this.removeFirst();
                    break;
                } else if (temp.data.nama.equalsIgnoreCase(key)) {
                    temp.next = temp.next.next;
                    if (temp.next == null) {
                        tail = temp;
                    }
                    break;
                }
                temp = temp.next;
            }
        }
    }
    public void removeAt(int index) {
        if (index == 0) {
            removeFirst();
        } else {
            Node26 temp = head;
            for (int i = 0; i < index - 1; i ++) {
                temp = temp.next;
            }
            temp.next = temp.next.next;
            if (temp.next == null) {
                tail = temp;
            }
        }
    }
}