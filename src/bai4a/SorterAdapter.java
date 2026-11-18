package bai4a;

public class SorterAdapter implements Sorter {

    // doi tuong can thich ung, giu bang composition
    private final LegacySorter legacySorter;

    public SorterAdapter(LegacySorter legacySorter) {
        this.legacySorter = legacySorter;
    }

    @Override
    public int[] sort(int[] arr) {
        // chuyen loi goi sort() sang quickSort() cua thu vien cu
        return legacySorter.quickSort(arr);
    }
}