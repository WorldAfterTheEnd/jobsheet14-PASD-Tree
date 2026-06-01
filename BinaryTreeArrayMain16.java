public class BinaryTreeArrayMain16 {
    public static void main (String[] args){
        BinaryTreeArray16 bta = new BinaryTreeArray16();
        Mahasiswa16 mhs1 = new Mahasiswa16("210001", "Ali", "A", 3.5);
        Mahasiswa16 mhs2 = new Mahasiswa16("210002", "Candra", "C", 3.41);
        Mahasiswa16 mhs3 = new Mahasiswa16("210003", "Badar", "B", 3.75);
        Mahasiswa16 mhs4 = new Mahasiswa16("210004", "Dewi", "B", 3.35);

        Mahasiswa16 mhs5 = new Mahasiswa16("210005", "Devi", "A", 3.48);
        Mahasiswa16 mhs6 = new Mahasiswa16("210006", "Ehsan", "D", 3.61);
        Mahasiswa16 mhs7 = new Mahasiswa16("210007", "Fizi", "B", 3.86);

        Mahasiswa16[] datMahasiswa = {mhs1, mhs2, mhs3, mhs4, mhs5, mhs6, mhs7, null, null, null};
        int idxLast = 6;
        bta.populateData(datMahasiswa, idxLast);
        System.out.println("\nInorder Traversal Mahasiswa: ");
        bta.traverseInOrder(0);

        // Tugas 4a: Menambahkan Node Secara BST
        System.out.println("\nMenambahkan mahasiswa baru dengan IPK 3.4 (BST):");
        bta.add(new Mahasiswa16("210008", "Gina", "C", 3.4));
        System.out.println("\nInorder Traversal setelah penambahan:");
        bta.traverseInOrder(0);

        // Tugas 4b: Traversal Pre-Order
        System.out.println("\nPre-Order Traversal Mahasiswa: ");
        bta.traversePreOrder(0);    
        
    }
}
