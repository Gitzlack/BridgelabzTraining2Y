import java.util.Arrays;

/**
 * Problem TC-3: Merge Sort Time Complexity
 * Sample Input Array: {8, 61, 2, 3, 4, 0}
 *
 * 1. Division / split tree:
 *
 *                    [8, 61, 2, 3, 4, 0]
 *                   /                    \
 *          [8, 61, 2]                    [3, 4, 0]
 *          /        \                    /        \
 *       [8, 61]     [2]              [3, 4]       [0]
 *       /    \                        /   \
 *     [8]    [61]                   [3]   [4]
 *
 *    After merges (bottom-up):
 *      [8] + [61] -> [8, 61]
 *      [8, 61] + [2] -> [2, 8, 61]
 *      [3] + [4] -> [3, 4]
 *      [3, 4] + [0] -> [0, 3, 4]
 *      [2, 8, 61] + [0, 3, 4] -> [0, 2, 3, 4, 8, 61]
 *
 * 2. Recurrence (recursion tree):
 *    T(N) = 2 T(N/2) + O(N)     // two halves + linear merge
 *    Tree has about log2(N) levels.
 *    Work at each level is O(N) (every element is copied during merge).
 *    Total: O(N) * O(log N) = O(N log N)
 *
 *    Final Big-O time complexity: O(N log N)
 */
public class MergeSortTimeComplexity {

    public static void mergeSort(int[] array) {
        if (array == null || array.length < 2) {
            return;
        }
        mergeSort(array, 0, array.length - 1);
    }

    private static void mergeSort(int[] array, int left, int right) {
        if (left >= right) {
            return;
        }
        int mid = left + (right - left) / 2;
        mergeSort(array, left, mid);
        mergeSort(array, mid + 1, right);
        merge(array, left, mid, right);
    }

    private static void merge(int[] array, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;
        int[] leftPart = new int[n1];
        int[] rightPart = new int[n2];

        for (int i = 0; i < n1; i++) {
            leftPart[i] = array[left + i];
        }
        for (int j = 0; j < n2; j++) {
            rightPart[j] = array[mid + 1 + j];
        }

        int i = 0;
        int j = 0;
        int k = left;
        while (i < n1 && j < n2) {
            if (leftPart[i] <= rightPart[j]) {
                array[k++] = leftPart[i++];
            } else {
                array[k++] = rightPart[j++];
            }
        }
        while (i < n1) {
            array[k++] = leftPart[i++];
        }
        while (j < n2) {
            array[k++] = rightPart[j++];
        }
    }

    public static void main(String[] args) {
        int[] sample = {8, 61, 2, 3, 4, 0};
        System.out.println("Before merge sort: " + Arrays.toString(sample));
        mergeSort(sample);
        System.out.println("After merge sort:  " + Arrays.toString(sample));
        System.out.println("Time complexity: O(N log N)");
    }
}
