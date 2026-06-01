public class BinaryTreeMain16 {
    public static void main(String[] args){

        int i = 0;
        if (i == 1) {
        
        
        BinaryTree16 bst = new BinaryTree16();

        bst.add(new Mahasiswa16("123", "Ali", "A", 3.5));
        bst.add(new Mahasiswa16("456", "Badar", "B", 3.8));
        bst.add(new Mahasiswa16("789", "Candra", "C", 3.21));
        bst.add(new Mahasiswa16("321", "Dewi", "A", 3.9));
    
        System.out.println("\nDaftar semua mahasiswa (In-order Traversal):");
        bst.traverseInOrder(bst.root);

        System.out.println("\nPencarian data mahasiswa :");
        System.out.print("Cari mahasiswa dengan ipk: 3.5 : ");
        String hasilCari = bst.find(3.5) ? "Ditemukan" : "Tidak Ditemukan";
        System.out.println(hasilCari);

        System.out.print("Cari mahasiswa dengan ipk: 3.22 : ");
        hasilCari = bst.find(3.22) ? "Ditemukan" : "Tidak Ditemukan";
        System.out.println(hasilCari);

        bst.add(new Mahasiswa16("654", "Devi", "A", 3.7));
        bst.add(new Mahasiswa16("987", "Ehsan", "D", 3.3));
        bst.add(new Mahasiswa16("145", "Fizi", "B", 3.4));
        System.out.println("\nDaftar semua mahasiswa setelah penambahan 3 mahasiswa:");
        System.out.println("InOrder Traversal:");
        bst.traverseInOrder(bst.root);
        System.out.println("\nPreOrder Traversal:");
        bst.traversePreOrder(bst.root);
        System.out.println("\nPostOrder Traversal:");
        bst.traversePostOrder(bst.root);

        System.out.println("\nPenghapusan data mahasiswa:");
        bst.delete(3.5);
        System.out.println("Daftar semua mahasiswa setelah penghapusan 1 mahasiswa (in order traversal):");
        bst.traverseInOrder(bst.root);

        }


        //tugas 1
        BinaryTree16 bstRekursif = new BinaryTree16();
        bstRekursif.addRekursif(new Mahasiswa16("123", "Ali", "A", 3.5));
        bstRekursif.addRekursif(new Mahasiswa16("456", "Badar", "B", 3.8));
        bstRekursif.addRekursif(new Mahasiswa16("789", "Candra", "C", 3.21));
        bstRekursif.addRekursif(new Mahasiswa16("321", "Dewi", "A", 3.9));
        // menampilkan semua data mahasiswa dengan traversal in-order
        System.out.println("\nDaftar semua mahasiswa (In-order Traversal) dengan metode rekursif:");
        bstRekursif.traverseInOrder(bstRekursif.root);

        //tugas 2a
        System.out.println("\nData mahasiswa dengan IPK paling kecil:");
        bstRekursif.cariMinIPK();

        //tugas 2b
        System.out.println("\nData mahasiswa dengan IPK paling besar:");
        bstRekursif.cariMaxIPK();

        //tugas 3
        System.out.println("\nData mahasiswa dengan IPK di atas 3.4:");
        bstRekursif.tampilMahasiswaIPKdiAtas(3.4);

    }
}
