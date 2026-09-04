/**
 * Problem SC-2: Binary Search Space Complexity
 * Sample Sorted Array: {0, 2, 3, 4, 8, 61}
 *
 * Auxiliary space complexity of Iterative Binary Search: O(1)
 *
 * Reasoning:
 * Only low, high, and mid (plus the target) are stored. The search never
 * allocates arrays or uses a recursion stack. Extra memory is constant
 * regardless of N.
 *
 * Note: a recursive binary search would use O(log N) stack frames in the
 * worst case. This file implements the iterative version required by the
 * assignment.
 */
public class BinarySearchSpaceComplexity {

    public static int iterativeBinarySearch(int[] array, int target) {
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
        System.out.println("Index of 8: " + iterativeBinarySearch(sorted, 8));
        System.out.println("Auxiliary space complexity (iterative): O(1)");
    }
}
