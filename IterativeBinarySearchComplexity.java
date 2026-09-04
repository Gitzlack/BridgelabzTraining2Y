/**
 * Problem TC-2: Iterative Binary Search Complexity
 * Sample Sorted Array: {0, 2, 3, 4, 8, 61}
 *
 * 1. Searching for target 4 — search range at each step:
 *    Array indices: 0:0, 1:2, 2:3, 3:4, 4:8, 5:61
 *
 *    Iteration 1: low = 0, high = 5, mid = (0+5)/2 = 2, arr[2] = 3
 *                 3 < 4, so discard left half: low = mid + 1 = 3
 *    Iteration 2: low = 3, high = 5, mid = (3+5)/2 = 4, arr[4] = 8
 *                 8 > 4, so discard right half: high = mid - 1 = 3
 *    Iteration 3: low = 3, high = 3, mid = 3, arr[3] = 4
 *                 Target found at index 3.
 *
 * 2. Worst-case comparisons for size N:
 *    Each step halves the remaining interval: N -> N/2 -> N/4 -> ... -> 1
 *    Number of steps k satisfies N / 2^k ≈ 1  =>  k ≈ log2(N)
 *    Time complexity: O(log N)
 */
public class IterativeBinarySearchComplexity {

    public static int binarySearch(int[] array, int target) {
        int low = 0;
        int high = array.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (array[mid] == target) {
                return mid;
            } else if (array[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] sorted = {0, 2, 3, 4, 8, 61};
        int index = binarySearch(sorted, 4);
        System.out.println("Target 4 found at index: " + index);
        System.out.println("Worst-case time complexity: O(log N)");
    }
}
