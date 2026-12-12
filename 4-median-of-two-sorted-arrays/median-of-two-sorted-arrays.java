 
import java.util.Scanner;

public class Solution {

    public static double findMedianSortedArrays(int[] nums1, int[] nums2) {

        // Always perform binary search on the smaller array
        if (nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1);
        }

        int m = nums1.length;
        int n = nums2.length;

        int low = 0;
        int high = m;

        while (low <= high) {

            int partitionX = (low + high) / 2;
            int partitionY = (m + n + 1) / 2 - partitionX;

            int maxLeftX = (partitionX == 0)
                    ? Integer.MIN_VALUE : nums1[partitionX - 1];

            int minRightX = (partitionX == m)
                    ? Integer.MAX_VALUE : nums1[partitionX];

            int maxLeftY = (partitionY == 0)
                    ? Integer.MIN_VALUE : nums2[partitionY - 1];

            int minRightY = (partitionY == n)
                    ? Integer.MAX_VALUE : nums2[partitionY];

            // Check whether correct partition is found
            if (maxLeftX <= minRightY && maxLeftY <= minRightX) {

                // Total elements are odd
                if ((m + n) % 2 == 1) {
                    return Math.max(maxLeftX, maxLeftY);
                }

                // Total elements are even
                else {
                    return (Math.max(maxLeftX, maxLeftY)
                            + (double) Math.min(minRightX, minRightY)) / 2;
                }
            }

            // Move towards left
            else if (maxLeftX > minRightY) {
                high = partitionX - 1;
            }

            // Move towards right
            else {
                low = partitionX + 1;
            }
        }

        return 0.0;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter size of first array:");
        int m = sc.nextInt();

        int[] nums1 = new int[m];

        System.out.println("Enter first sorted array elements:");
        for (int i = 0; i < m; i++) {
            nums1[i] = sc.nextInt();
        }

        System.out.println("Enter size of second array:");
        int n = sc.nextInt();

        int[] nums2 = new int[n];

        System.out.println("Enter second sorted array elements:");
        for (int i = 0; i < n; i++) {
            nums2[i] = sc.nextInt();
        }

        double result = findMedianSortedArrays(nums1, nums2);

        System.out.println("Median = " + result);

        sc.close();
    }
}
