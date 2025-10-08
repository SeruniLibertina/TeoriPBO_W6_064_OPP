package StudiKasus2;

public class Sorting {
    // Method selectionSort dihapus karena tidak digunakan.
    // Hanya method insertionSort yang dibutuhkan untuk tugas ini.

    // Insertion Sort (diubah menjadi Descending)
    public static void insertionSort(Comparable[] list) {
        for (int index = 1; index < list.length; index++) {
            Comparable key = list[index];
            int position = index;
            // Tanda diubah menjadi > untuk mengurutkan secara descending
            while (position > 0 && key.compareTo(list[position - 1]) > 0) {
                list[position] = list[position - 1];
                position--;
            }
            list[position] = key;
        }
    }
}