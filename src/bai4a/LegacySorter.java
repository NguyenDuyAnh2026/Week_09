package bai4a;

// thu vien cu, khong duoc sua
public class LegacySorter {

    public int[] quickSort(int[] arr) {
        // sao chep de khong lam thay doi mang dau vao
        int[] result = arr.clone();
        quickSortRange(result, 0, result.length - 1);
        return result;
    }

    private void quickSortRange(int[] a, int low, int high) {
        if (low < high) {
            int p = partition(a, low, high);
            quickSortRange(a, low, p - 1);
            quickSortRange(a, p + 1, high);
        }
    }

    private int partition(int[] a, int low, int high) {
        // chon phan tu cuoi lam chot
        int pivot = a[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (a[j] <= pivot) {
                i++;
                int tmp = a[i];
                a[i] = a[j];
                a[j] = tmp;
            }
        }
        int tmp = a[i + 1];
        a[i + 1] = a[high];
        a[high] = tmp;
        return i + 1;
    }
}