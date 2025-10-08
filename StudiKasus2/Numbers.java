package StudiKasus2;

import java.util.Scanner;
public class Numbers {
    public static void main(String[] args) {
        // Ubah dari int[] menjadi Integer[] [cite: 134]
        Integer[] intList;
        int size;
        Scanner scan = new Scanner(System.in);
        System.out.print("\nHow many integers do you want to sort? ");
        size = scan.nextInt();
        // Ubah dari new int[size] menjadi new Integer[size] [cite: 134]
        intList = new Integer[size];
        System.out.println("\nEnter the numbers...");
        for (int i = 0; i < size; i++) {
            intList[i] = scan.nextInt();
        }

        // Memanggil insertionSort (descending) sesuai soal [cite: 138]
        Sorting.insertionSort(intList);

        System.out.println("\nYour numbers in sorted order (descending)...");
        for (int i = 0; i < size; i++) {
            System.out.print(intList[i] + " ");
        }
        System.out.println();
         scan.close(); 
    }
}
