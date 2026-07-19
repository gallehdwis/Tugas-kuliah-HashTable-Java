/*
 * Tugas: Implementasi Hash Table dari awal (tanpa HashMap bawaan Java)
 * Metode collision resolution: Separate Chaining (pakai Linked List sendiri)
 * Ukuran array awal: 10
 * Fungsi hash: pembagian (modulo)
 */

public class HashTable {

    // Node buat linked list, satu node nyimpen satu pasangan key-value
    class Node {
        int key;
        String value;
        Node next;

        Node(int key, String value) {
            this.key = key;
            this.value = value;
            this.next = null;
        }
    }

    private Node[] table; // array of linked list (chaining)
    private int size;     // ukuran array

    // Constructor, ukuran awal 10 sesuai soal
    public HashTable() {
        size = 10;
        table = new Node[size];
    }

    // Fungsi hash pakai modulo
    private int hash(int key) {
        return key % size;
    }

    // a. insert(key, value)
    public void insert(int key, String value) {
        int index = hash(key);
        Node newNode = new Node(key, value);

        if (table[index] == null) {
            // slot masih kosong, langsung taruh
            table[index] = newNode;
        } else {
            // udah ada isinya, aku cek dulu apa key udah ada (biar bisa update)
            Node current = table[index];
            while (current.next != null) {
                if (current.key == key) {
                    current.value = value; // key ternyata udah ada, jadi update value aja
                    return;
                }
                current = current.next;
            }
            if (current.key == key) {
                current.value = value;
                return;
            }
            // key ternyata belum ada, tak tambahin di ujung list (chaining)
            current.next = newNode;
        }
    }

    // b. search(key)
    public String search(int key) {
        int index = hash(key);
        Node current = table[index];

        while (current != null) {
            if (current.key == key) {
                return current.value;
            }
            current = current.next;
        }
        return "Tidak ditemukan";
    }

    // c. remove(key)
    public void remove(int key) {
        int index = hash(key);
        Node current = table[index];
        Node prev = null;

        while (current != null) {
            if (current.key == key) {
                if (prev == null) {
                    // node yang dihapus ada di depan list
                    table[index] = current.next;
                } else {
                    prev.next = current.next;
                }
                System.out.println("Key " + key + " berhasil dihapus.");
                return;
            }
            prev = current;
            current = current.next;
        }
        System.out.println("Key " + key + " tidak ditemukan, tidak ada yang dihapus.");
    }

    // d. display()
    public void display() {
        System.out.println("===== Isi Hash Table =====");
        for (int i = 0; i < size; i++) {
            System.out.print("Index " + i + " : ");
            Node current = table[i];
            if (current == null) {
                System.out.println("kosong");
            } else {
                StringBuilder sb = new StringBuilder();
                while (current != null) {
                    sb.append("(").append(current.key).append(", ").append(current.value).append(") -> ");
                    current = current.next;
                }
                sb.append("null");
                System.out.println(sb.toString());
            }
        }
        System.out.println("===========================");
    }

    // Main buat testing
    public static void main(String[] args) {
        HashTable ht = new HashTable();

        // insert beberapa data
        ht.insert(43, "Ojan");
        ht.insert(22, "Galleh");
        ht.insert(1, "Abi");
        ht.insert(12, "Sofi");
        ht.insert(34, "Rosa");
        ht.insert(56, "Haris");
        ht.insert(77, "Iqvan");
        ht.insert(88, "Filzah");

        ht.display();

        // testing search
        System.out.println("\nSearch key 12: " + ht.search(12));
        System.out.println("Search key 99: " + ht.search(99));

        // testing remove
        System.out.println();
        ht.remove(12);
        ht.remove(99); // key yang gak ada

        ht.display();
    }
}
