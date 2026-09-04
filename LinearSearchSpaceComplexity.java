/**
 * Problem SC-1: Linear Search Space Complexity
 * Sample Input Array: {8, 61, 2, 3, 4, 0}
 *
 * Auxiliary space complexity of iterative Linear Search: O(1)
 *
 * Reasoning:
 * The input array of size N is already given (that storage is not extra).
 * The algorithm uses a handful of scalar variables (loop index, target,
 * return index). Their memory does not grow with N, so extra / auxiliary
 * space is constant: O(1).
 */
public class LinearSearchSpaceComplexity {

    public static int linearSearch(int[] array, int target) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == target) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] sample = {8, 61, 2, 3, 4, 0};
        System.out.println("Index of 3: " + linearSearch(sample, 3));
        System.out.println("Auxiliary space complexity: O(1)");
    }
}
