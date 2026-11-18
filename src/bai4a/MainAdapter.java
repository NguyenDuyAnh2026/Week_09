package bai4a;

import java.util.Arrays;

public class MainAdapter {

    public static void main(String[] args) {

        // he thong chi biet interface Sorter
        Sorter sorter = new SorterAdapter(new LegacySorter());

        int[] arr = {5, 2, 9, 1, 7, 3};
        int[] sorted = sorter.sort(arr);

        System.out.println("Truoc khi sap xep: " + Arrays.toString(arr));
        System.out.println("Sau khi sap xep:   " + Arrays.toString(sorted));
    }
}