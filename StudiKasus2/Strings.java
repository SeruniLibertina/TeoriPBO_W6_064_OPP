package StudiKasus2;

import java.util.Scanner;

public class Strings {
    public static void main(String[] args) {
        String[] stringList;
        int size;
        Scanner scan = new Scanner(System.in);

        System.out.print("\nHow many strings do you want to sort? ");
        size = scan.nextInt();
        scan.nextLine(); // Konsumsi newline character setelah nextInt()

        stringList = new String[size];
        System.out.println("\nEnter the strings...");
        for (int i = 0; i < size; i++) {
            stringList[i] = scan.nextLine();
        }

        Sorting.insertionSort(stringList);

        System.out.println("\nYour strings in sorted order (descending alphabetical)...");
        for (int i = 0; i < size; i++) {
            System.out.println(stringList[i]);
        }
        
        // Menutup scanner untuk menghilangkan warning "resource leak"
        scan.close();
    }
}