import java.util.Arrays;

public class QuickSort {

    public static void quickSort(int[] arr) {
        if (arr == null || arr.length < 2) return;
        quickSort(arr, 0, arr.length - 1);
    }

    private static void quickSort(int[] arr, int lo, int hi) {
        if (lo >= hi) return;              // 0 或 1 个元素，已有序
        int p = partition(arr, lo, hi);    // p 是 pivot 的最终位置
        quickSort(arr, lo, p - 1);
        quickSort(arr, p + 1, hi);
    }

    // Lomuto 分区：以 arr[hi] 为 pivot，返回其最终下标
    private static int partition(int[] arr, int lo, int hi) {
        int pivot = arr[hi];
        int i = lo;                        // [lo, i) 是小于 pivot 的区域
        for (int j = lo; j < hi; j++) {
            if (arr[j] < pivot) {
                swap(arr, i, j);
                i++;
            }
        }
        swap(arr, i, hi);                  // pivot 归位到分界处
        return i;
    }

    private static void swap(int[] arr, int i, int j) {
        int t = arr[i];
        arr[i] = arr[j];
        arr[j] = t;
    }

    public static void main(String[] args) {
        int[] arr = {9, 5, 8, 3, 2, 7, 1, 10, 6, 4};
        quickSort(arr);
        System.out.println(Arrays.toString(arr));
    }
}
