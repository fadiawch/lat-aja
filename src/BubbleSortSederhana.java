import java.util.Arrays;

public class BubbleSortSederhana {

    // fungsi menunjukkan isi array
    private static void printArray(int[] arr) {
        // Cetak isi array
        System.out.print("[" + Arrays.toString(arr).replaceAll("[\\[\\]\\s]", "") + "]");
    }

    // fungsi utama Bubble Sort
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        // untuk cek swapp
        boolean swapped;

        // Loop 1 (menghitung total lintasan)
        for (int i = 0; i < n - 1; i++) {
            swapped = false; // Setiap mulai Lintasan baru, anggap belum ada tukaran
            int tahap = 0;

            System.out.println("\nLintasan " + (i + 1) + ":");

            // Loop 2 (untuk banding tiap pasang data)
            // i "krn data yg kanan sdh pasti urut)
            for (int j = 0; j < n - 1 - i; j++) {
                tahap++;


                if (arr[j] > arr[j + 1]) {
                    // Tulis di output bahwa terjadi TUKAR
                    System.out.print("Tahap " + tahap + " tukar antara " + arr[j] + " dan " + arr[j+1] + " :");

                    // --- Proses Tukar Data ---
                    int temp = arr[j]; // Simpan nilai arr[j] pd 'temp'
                    arr[j] = arr[j + 1]; // Pindahkan arr[j+1] pd arr[j]
                    arr[j + 1] = temp;   // Pindahkan nilai dari 'temp' ke arr[j+1]
                    // -------------------------

                    swapped = true; // jika ada penukaran
                    printArray(arr); // Tampilkan array setelah ditukar
                    System.out.println();

                } else {
                    // Kalau data udah urut tdk perlu swap
                    System.out.print("Tahap " + tahap + " data tetap :");
                    printArray(arr); // Tampilkan array (isinya sama)
                    System.out.println();
                }
            }


            // cek, jika 'swapped' masih FALSE, jd tdk ada data yang perlu ditukar.
            // jd semua data sudah urut. dan berhenti pd loop 1 (break).
            if (swapped == false) {
                System.out.println("\nArray sudah urut " + (i + 1) + ".");
                break;
            }
        }
    }

    public static void main(String[] args) {
        // Contoh data dari tugas: 54972
        int[] dataArray = {5, 4, 9, 7, 2};

        System.out.println("Data Awal: " + Arrays.toString(dataArray));

        // Panggil fungsi pengurutan
        bubbleSort(dataArray);

        System.out.println("\n-------------------------------------------");
        System.out.println("Hasil Akhir: " + Arrays.toString(dataArray));
    }
}