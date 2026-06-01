public class BinaryTreeArray16 {
    Mahasiswa16[] dataMahasiswa;
    int idxLast;

    public BinaryTreeArray16(){
        this.dataMahasiswa = new Mahasiswa16[10];
    }

    void populateData(Mahasiswa16 dataMhs[], int idxLast){
        this.dataMahasiswa = dataMhs;
        this.idxLast = idxLast;
    }

    void traverseInOrder(int idxStart){
        if (idxStart <= idxLast) {
            if (dataMahasiswa[idxStart] != null) {
                traverseInOrder(2 * idxStart + 1);
                dataMahasiswa[idxStart].tampilInformasi();
                traverseInOrder(2 * idxStart + 2);
            }
        }
    }

   



   

    // =================================================================================================
    // TUGAS 4a: Method add(Mahasiswa data) untuk mengisi struktur array secara BST
    public void add(Mahasiswa16 objekBaru) {
        if (idxLast == -1) { 
            // Jika pohon kosong, langsung isi di indeks akar utama (0)
            dataMahasiswa[0] = objekBaru;
            idxLast = 0;
            return;
        }

        int current = 0; // Mulai pencarian posisi dari akar
        while (current < dataMahasiswa.length) {
            // Aturan penempatan BST berdasarkan IPK
            if (objekBaru.ipk < dataMahasiswa[current].ipk) {
                int leftChildIdx = 2 * current + 1;
                if (leftChildIdx >= dataMahasiswa.length) {
                    System.out.println("Ukuran array penampung tree penuh!");
                    return;
                }
                if (dataMahasiswa[leftChildIdx] == null) {
                    dataMahasiswa[leftChildIdx] = objekBaru;
                    if (leftChildIdx > idxLast) idxLast = leftChildIdx;
                    return;
                }
                current = leftChildIdx; // Geser ke kiri bawah
            } else {
                int rightChildIdx = 2 * current + 2;
                if (rightChildIdx >= dataMahasiswa.length) {
                    System.out.println("Ukuran array penampung tree penuh!");
                    return;
                }
                if (dataMahasiswa[rightChildIdx] == null) {
                    dataMahasiswa[rightChildIdx] = objekBaru;
                    if (rightChildIdx > idxLast) idxLast = rightChildIdx;
                    return;
                }
                current = rightChildIdx; // Geser ke kanan bawah
            }
        }
    }

    // TUGAS 4b: Method penelusuran Pre-Order (Root - Left - Right)
    public void traversePreOrder(int idxStart) {
        if (idxStart <= idxLast && dataMahasiswa[idxStart] != null) {
            // Cetak Root/Induk terlebih dahulu
            System.out.print(dataMahasiswa[idxStart].nama + " (IPK: " + dataMahasiswa[idxStart].ipk + ")  ");
            // Menelusuri anak cabang kiri
            traversePreOrder(2 * idxStart + 1);
            // Menelusuri anak cabang kanan
            traversePreOrder(2 * idxStart + 2);
        }
    }
}
