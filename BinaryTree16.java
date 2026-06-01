public class BinaryTree16 {
    Node16 root;

    public BinaryTree16() {
        root = null;
    }

    public boolean isEmpty() {
        return root == null;
    }

    public void add(Mahasiswa16 mahasiswa){
        Node16 newNode = new Node16(mahasiswa);
        if (isEmpty()) {
            root = newNode;
        } else {
            Node16 current = root;
            Node16 parent = null;
            while (true) {
                parent = current;
                if (mahasiswa.ipk < current.mahasiswa.ipk) {
                    current = current.left;
                    if (current == null) {
                        parent.left = newNode;
                        return;
                    }
                } else {
                    current = current.right;
                    if (current == null) {
                        parent.right = newNode;
                        return;
                    }
                }
            }
        }
    }

    boolean find(double ipk) {
        boolean result = false;
        Node16 current = root;
        while (current != null){
            if (current.mahasiswa.ipk == ipk) {
                result = true;
                break;
            } else if (ipk < current.mahasiswa.ipk) {
                current = current.right;
            } else {
                current = current.left;
            }
        }
        return result;
    }

    void traversePreOrder(Node16 node) {
        if (node != null) {
            node.mahasiswa.tampilInformasi();
            traversePreOrder(node.left);
            traversePreOrder(node.right);
        }
    }

    void traverseInOrder(Node16 node) {
        if (node != null) {
            traverseInOrder(node.left);
            node.mahasiswa.tampilInformasi();
            traverseInOrder(node.right);
        }
    }

    void traversePostOrder(Node16 node) {
        if (node != null) {
            traversePostOrder(node.left);
            traversePostOrder(node.right);
            node.mahasiswa.tampilInformasi();
        }
    }

    Node16 getSuccessor(Node16 del) {
        Node16 successor = del.right;
        Node16 successorParent = del;
        while (successor.left != null) {
            successorParent = successor;
            successor = successor.left;
        }
        if (successor != del.right) {
            successorParent.left = successor.right;
            successor.right = del.right;
        }
        return successor;
    }

    void delete(double ipk) {
        if (isEmpty()){
            System.out.println("Tree is empty");
            return;
        }
        //cari node (current) yang akan dihapus
        Node16 parent = root;
        Node16 current = root;
        boolean isLeftChild = false;
        while (current != null){
            if (current.mahasiswa.ipk == ipk) {
                break;
            } else if (ipk < current.mahasiswa.ipk) {
                parent = current;
                current = current.left;
                isLeftChild = true;
            } else {
                parent = current;
                current = current.right;
                isLeftChild = false;
            }
        }
        
        //penghapusan
        if (current == null) {
            System.out.println("Data not found");
            return;
        }else{
            if (current.left == null && current.right == null){
                if (current == root){
                    root = null;
                } else {
                    if (isLeftChild) {
                        parent.left = null;
                    } else {
                        parent.right = null;
                    }
                }
            } else if (current.left == null) { // jika hanya punya 1 anak kanan
                if (current == root) {
                    root = current.right;
                } else {
                    if (isLeftChild) {
                        parent.left = current.right;
                    } else {
                        parent.right = current.right;
                    }
                }
            } else if (current.right == null) { // jika hanya punya 1 anak kiri
                if (current == root) {
                    root = current.left;
                } else {
                    if (isLeftChild) {
                        parent.left = current.left;
                    } else {
                        parent.right = current.left;
                    }
                }
            } else { // jika memiliki 2 anak
                Node16 successor = getSuccessor(current);
                System.out.println("Jika 2 anak, current = ");
                current.mahasiswa.tampilInformasi();
                if (current == root) {
                    root = successor;
                } else {
                    if (isLeftChild) {
                        parent.left = successor;
                    } else {
                        parent.right = successor;
                    }
                }
                successor.left = current.left;
            }
        }
    }

    // ===================================================================================
    // TUGAS 1: Menambahkan Node Secara Rekursif (addRekursif)
    public void addRekursif(Mahasiswa16 mahasiswa) {
        root = addRekursifHelper(root, mahasiswa);
    }

    private Node16 addRekursifHelper(Node16 current, Mahasiswa16 mahasiswa) {
        // Base case: jika posisi kosong (null) tercapai, buat dan kembalikan node baru
        if (current == null) {
            return new Node16(mahasiswa);
        }

        // Aturan BST: IPK lebih kecil ke kiri, lebih besar/sama dengan ke kanan
        if (mahasiswa.ipk < current.mahasiswa.ipk) {
            current.left = addRekursifHelper(current.left, mahasiswa);
        } else {
            current.right = addRekursifHelper(current.right, mahasiswa);
        }

        return current;
    }


    // TUGAS 2a: Menampilkan Data Mahasiswa dengan IPK Paling Kecil
    public void cariMinIPK() {
        if (isEmpty()) {
            System.out.println("Tree is empty");
            return;
        }
        
        // Aturan BST: Nilai terkecil selalu berada di ujung cabang paling kiri
        Node16 current = root;
        while (current.left != null) {
            current = current.left;
        }
        
        System.out.println("=== MAHASISWA IPK TERKECIL ===");
        current.mahasiswa.tampilInformasi();
    }


    // TUGAS 2b: Menampilkan Data Mahasiswa dengan IPK Paling Besar
    public void cariMaxIPK() {
        if (isEmpty()) {
            System.out.println("Tree is empty");
            return;
        }
        
        // Aturan BST: Nilai terbesar selalu berada di ujung cabang paling kanan
        Node16 current = root;
        while (current.right != null) {
            current = current.right;
        }
        
        System.out.println("=== MAHASISWA IPK TERBESAR ===");
        current.mahasiswa.tampilInformasi();
    }


    // TUGAS 3: Menampilkan Data Mahasiswa dengan IPK di Atas Batas Tertentu
    public void tampilMahasiswaIPKdiAtas(double ipkBatas) {
        if (isEmpty()) {
            System.out.println("Tree is empty");
            return;
        }
        System.out.println("=== DAFTAR MAHASISWA DENGAN IPK > " + ipkBatas + " ===");
        tampilIPKdiAtasHelper(root, ipkBatas);
    }

    private void tampilIPKdiAtasHelper(Node16 current, double ipkBatas) {
        if (current != null) {
            // Menggunakan penelusuran secara In-Order (Kiri - Root - Kanan)
            tampilIPKdiAtasHelper(current.left, ipkBatas);
            
            // Cek kondisi batasan IPK
            if (current.mahasiswa.ipk > ipkBatas) {
                current.mahasiswa.tampilInformasi();
                System.out.println("-------------------------");
            }
            
            tampilIPKdiAtasHelper(current.right, ipkBatas);
        }
    }


}



