import java.util.Arrays;

/**
 * Problem SC-3: Merge Sort Space Complexity
 * Sample Input Array: {8, 61, 2, 3, 4, 0}
 *
 * 1. Why extra memory is required, and auxiliary space:
 *    Merge combines two already-sorted halves into one sorted run. Those
 *    halves occupy overlapping ranges of the original array, so the merge
 *    cannot overwrite the source in place without losing unread values.
 *    Typical implementations copy the left and right runs into temporary
 *    arrays of total length equal to the current subarray (up to N).
 *    Recursion depth is O(log N) stack frames, but the dominant extra
 *    storage is the temporary buffers: auxiliary space O(N).
 *
 * 2. Comparison with in-place sorts:
 *    Insertion Sort uses a few extra variables only: auxiliary space O(1).
 *    Classic Quick Sort (in-place partition) uses O(1) extra array space
 *    plus O(log N) expected / O(N) worst-case recursion stack.
 *    Merge Sort therefore uses more heap memory than Insertion Sort or
 *    typical in-place Quick Sort; that is the cost of its stable
 *    O(N log N) worst-case time.
 */
public class MergeSortSpaceComplexity {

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

        System.arraycopy(array, left, leftPart, 0, n1);
        System.arraycopy(array, mid + 1, rightPart, 0, n2);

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
        mergeSort(sample);
        System.out.println("Sorted array: " + Arrays.toString(sample));
        System.out.println("Auxiliary space complexity: O(N)");
    }
}
