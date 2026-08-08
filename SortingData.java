
  /**
     * Nama: Nalendro Agung Wicaksono
     * NIM: 250401020137
     * Kelas: IF207
     * Nama Matakuliah: Struktur Data dan Algoritma
     */

  
public class SortingData {

    public static void main(String[] args) {
        String[][] dataAwal = {
            {"Fahmi", "Jakarta"},
            {"Romi", "Solo"},
            {"Andri", "Jakarta"},
            {"Fadillah", "Banyuwangi"},
            {"Ruli", "Bandung"},
            {"Rudi", "Bali"},
            {"Dendi", "Purwokerto"},
            {"Zaki", "Madiun"}
        };


        System.out.println("--- Data Awal ---");
        printFirstData(dataAwal);

        System.out.println("--- Hasil Bubble Sort ---");
        String[][] dataBubble = salinDataAwal(dataAwal);
        bubbleSort(dataBubble);
        printFirstData(dataBubble);

        System.out.println("\n--- Hasil Selection Sort ---");
        String[][] dataSelection = salinDataAwal(dataAwal);
        selectionSort(dataSelection);
        printFirstData(dataSelection);
    }

    public static void bubbleSort(String[][] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                int comparison = arr[j][0].compareTo(arr[j + 1][0]);
                if (comparison > 0) {
                    String[] temp = arr[j];
                    arr[j] = arr[j + 1];
                arr[j + 1] = temp;
                }
            }
        }
    }

    public static void selectionSort(String[][] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j][0].compareTo(arr[minIdx][0]) < 0) {
                    minIdx = j;
                }
            }
         String[] temp = arr[i];
            arr[i] = arr[minIdx];
            arr[minIdx] = temp;
        }
    }

    public static String[][] salinDataAwal(String[][] sumber) {
        String[][] hasil = new String[sumber.length][2];
        for (int i = 0; i < sumber.length; i++) {
            hasil[i][0] = sumber[i][0];
            hasil[i][1] = sumber[i][1];
        }
        return hasil;
    }

    public static void printFirstData(String[][] arr) {
        System.out.printf("%-15s | %s\n", "Nama", "Alamat");
        System.out.println("---------------------------------");
        for (int i = 0; i < arr.length; i++) {
            System.out.printf("%-15s | %s\n", arr[i][0], arr[i][1]);
        }
    }
}