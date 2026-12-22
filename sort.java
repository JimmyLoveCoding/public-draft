import java.util.Arrays;
import java.util.Random;

/**
 * 快排 + 归并 混合排序：
 *   主干用随机快排（原地、快），
 *   小段 (<= 16) 和「递归深度超限」时交给归并排序收尾，
 *   保证最坏情况也是 O(n log n)。
 */
public class QuickMergeSort {

    private static final int SMALL = 16;               // 小段阈值：直接归并
    private static final Random RND = new Random();

    public static void sort(int[] arr) {
        if (arr == null || arr.length < 2) return;
        // 允许的最大递归深度 2*log2(n)：用光了说明快排走了最坏路径
        int maxDepth = 2 * (31 - Integer.numberOfLeadingZeros(arr.length));
        sort(arr, 0, arr.length - 1, maxDepth);
    }

    private static void sort(int[] arr, int lo, int hi, int depth) {
        if (lo >= hi) return;
        int len = hi - lo + 1;
        if (len <= SMALL || depth == 0) {              // 小段 / 快排"运气太差" → 归并收尾
            mergeSort(arr, lo, hi, new int[len]);
            return;
        }
        swap(arr, lo + RND.nextInt(len), hi);          // 随机 pivot 挪到末尾，避免有序输入退化
        int p = partition(arr, lo, hi);
        sort(arr, lo, p - 1, depth - 1);
        sort(arr, p + 1, hi, depth - 1);
    }

    // ---------- 快排部分：Lomuto 分区（同上一版） ----------
    private static int partition(int[] arr, int lo, int hi) {
        int pivot = arr[hi];
        int i = lo;                                    // [lo, i) 是小于 pivot 的区域
        for (int j = lo; j < hi; j++) {
            if (arr[j] < pivot) {
                swap(arr, i, j);
                i++;
            }
        }
        swap(arr, i, hi);                              // pivot 归位
        return i;
    }

    // ---------- 归并部分：对 arr[lo..hi] 排序 ----------
    private static void mergeSort(int[] arr, int lo, int hi, int[] tmp) {
        if (lo >= hi) return;
        int mid = (lo + hi) >>> 1;
        mergeSort(arr, lo, mid, tmp);
        mergeSort(arr, mid + 1, hi, tmp);
        int i = lo, j = mid + 1, k = 0;
        while (i <= mid && j <= hi) tmp[k++] = arr[i] <= arr[j] ? arr[i++] : arr[j++];
        while (i <= mid) tmp[k++] = arr[i++];
        while (j <= hi) tmp[k++] = arr[j++];
        System.arraycopy(tmp, 0, arr, lo, hi - lo + 1);
    }

    private static void swap(int[] arr, int i, int j) {
        int t = arr[i];
        arr[i] = arr[j];
        arr[j] = t;
    }

    public static void main(String[] args) {
        int[] arr = {9, 5, 8, 3, 2, 7, 1, 10, 6, 4};
        sort(arr);
        System.out.println(Arrays.toString(arr));
    }
}
