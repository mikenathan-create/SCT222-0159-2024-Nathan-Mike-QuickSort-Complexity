import java.util.Arrays;

public class QuickSortWorstCase {

    static long count = 0;
    static int depth = 0;
    static int maxDepth = 0;

    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            depth++;
            if (depth > maxDepth) {
                maxDepth = depth;
            }

            int mid = partition(arr, low, high);
            quickSort(arr, low, mid - 1);
            quickSort(arr, mid + 1, high);

            depth--;
        }
    }

    public static int partition(int[] arr, int low, int high) {
        int pivot = arr[low];
        int i = low;
        int j = high;

        while (i < j) {
            while (i <= high - 1 && arr[i] <= pivot) {
                count++;
                i++;
            }
            while (j >= low + 1 && arr[j] > pivot) {
                count++;
                j--;
            }
            if (i < j) {
                swap(arr, i, j);
            }
        }
        swap(arr, low, j);
        return j;
    }

    public static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void main(String[] args) {
        int[] nums = {10, 15, 20, 30, 40};
        System.out.println("Sorted Input: " + Arrays.toString(nums));

        quickSort(nums, 0, nums.length - 1);

        System.out.println("Output: " + Arrays.toString(nums));
        System.out.println("n = " + nums.length);
        System.out.println("Comparisons (Time O(n^2)): " + count);
        System.out.println("Max Recursion Depth (Space O(n)): " + maxDepth);
        System.out.println();

        int[] sizes = {100, 500, 1000, 2000, 4000};
        for (int n : sizes) {
            int[] arr = new int[n];
            for (int k = 0; k < n; k++) {
                arr[k] = (k + 1) * 5;
            }

            count = 0;
            depth = 0;
            maxDepth = 0;

            long start = System.nanoTime();
            quickSort(arr, 0, arr.length - 1);
            long end = System.nanoTime();

            double timeMs = (end - start) / 1000000.0;
            System.out.println("Size: " + n + " | Comparisons: " + count + " | Stack Depth: " + maxDepth + " | Time: " + timeMs + " ms");
        }
    }
}
