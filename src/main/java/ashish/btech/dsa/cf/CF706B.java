package ashish.btech.dsa.cf;

import java.util.Arrays;
import java.util.Scanner;

public class CF706B {

    public static int binarySearch(int[] nums, int target, int leftIndex, int rightIndex) {
        if (leftIndex <= rightIndex) {
            int midIndex = leftIndex + (rightIndex - leftIndex) / 2;
            if (target >= nums[midIndex] && target < nums[midIndex + 1]) return 1 + midIndex;
            if (target >= nums[midIndex + 1]) return binarySearch(nums, target, midIndex + 1, rightIndex);
            if (target < nums[midIndex]) return binarySearch(nums, target, leftIndex, midIndex);
        }
        return 1;
    }

    public static int binarySearch(int[] nums, int target) {
        if (nums[0] > target) return 0;
        if (nums[nums.length - 1] <= target) return nums.length;
        return binarySearch(nums, target, 0, nums.length - 1);
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
            int[] prices = new int[n];
            for (int i = 0; i < n; i++) {
                prices[i] = sc.nextInt();
            }
            int days = sc.nextInt();
            int[] coffeeShops = new int[days];
            Arrays.sort(prices);
            for (int i = 0; i < days; i++) {
                int val = sc.nextInt();
                coffeeShops[i] = CF706B.binarySearch(prices, val);
            }
            for (int i : coffeeShops) {
                System.out.println(i);
            }
        }
    }
}
