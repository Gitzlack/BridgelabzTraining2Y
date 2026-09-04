/**
 * Problem TC-1: Linear Search Time Complexity
 * Sample Input Array: {8, 61, 2, 3, 4, 0}
 *
 * Time complexity answers:
 *
 * 1. Best Case: O(1)
 *    Target 8 is at index 0. Linear search compares the first element and
 *    returns immediately. A constant number of operations is independent of N.
 *
 * 2. Worst Case: O(N)
 *    Target 0 is at the last index, or a missing value such as 5 is never found.
 *    The algorithm inspects every element, so work grows linearly with N.
 *
 * 3. Average Case: O(N)
 *    If the target is equally likely at any index (or absent), the expected
 *    number of comparisons is about N/2, which is still Theta(N) / O(N).
 */
public class LinearSearchTimeComplexity {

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

        int bestIndex = linearSearch(sample, 8);
        int worstPresent = linearSearch(sample, 0);
        int notFound = linearSearch(sample, 5);

        System.out.println("Best case target 8 found at index: " + bestIndex);
        System.out.println("Worst case target 0 found at index: " + worstPresent);
        System.out.println("Missing target 5 index: " + notFound);
        System.out.println("Best Case: O(1), Worst Case: O(N), Average Case: O(N)");
    }
}
