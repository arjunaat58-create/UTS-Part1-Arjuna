package utspart1_arjuna;

class Mahasiswa {
    String nama;
    int nilai;

    Mahasiswa(String nama, int nilai) {
        this.nama = nama;
        this.nilai = nilai;
    }
}

public class UTSPart1 {

    // tampilkan data
    static void tampil(Mahasiswa[] data) {
        for (Mahasiswa m : data) {
            System.out.println(m.nama + " - " + m.nilai);
        }
        System.out.println();
    }

    // Bubble Sort (descending)
    static void bubbleSort(Mahasiswa[] data) {
        for (int i = 0; i < data.length - 1; i++) {
            for (int j = 0; j < data.length - i - 1; j++) {
                if (data[j].nilai < data[j + 1].nilai) {
                    Mahasiswa temp = data[j];
                    data[j] = data[j + 1];
                    data[j + 1] = temp;
                }
            }
        }
    }

    // Insertion Sort (descending)
    static void insertionSort(Mahasiswa[] data) {
        for (int i = 1; i < data.length; i++) {
            Mahasiswa key = data[i];
            int j = i - 1;

            while (j >= 0 && data[j].nilai < key.nilai) {
                data[j + 1] = data[j];
                j--;
            }
            data[j + 1] = key;
        }
    }

    // Selection Sort (descending)
    static void selectionSort(Mahasiswa[] data) {
        for (int i = 0; i < data.length - 1; i++) {
            int max = i;
            for (int j = i + 1; j < data.length; j++) {
                if (data[j].nilai > data[max].nilai) {
                    max = j;
                }
            }
            Mahasiswa temp = data[i];
            data[i] = data[max];
            data[max] = temp;
        }
    }

    public static void main(String[] args) {

        Mahasiswa[] data = {
            new Mahasiswa("ADES ABRAHAM", 75),
            new Mahasiswa("AJI SAPUTRA", 75),
            new Mahasiswa("ALDO PRATAMA", 77),
            new Mahasiswa("ANDRE SAPUTRA", 77),
            new Mahasiswa("ARIL ARDIANSYAH", 75),
            new Mahasiswa("ARKA MUSANURIL FATDILLAH", 75),
            new Mahasiswa("AYU DESVITASARI", 85),
            new Mahasiswa("DAVID PRATAMA", 78),
            new Mahasiswa("DIKA AZEVIA", 80),
            new Mahasiswa("DIMAS MANGGALA", 78)
        };

        System.out.println("=== DATA AWAL ===");
        tampil(data);

        System.out.println("=== BUBBLE SORT ===");
        Mahasiswa[] bubble = data.clone();
        bubbleSort(bubble);
        tampil(bubble);

        System.out.println("=== INSERTION SORT ===");
        Mahasiswa[] insertion = data.clone();
        insertionSort(insertion);
        tampil(insertion);

        System.out.println("=== SELECTION SORT ===");
        Mahasiswa[] selection = data.clone();
        selectionSort(selection);
        tampil(selection);
    }
}