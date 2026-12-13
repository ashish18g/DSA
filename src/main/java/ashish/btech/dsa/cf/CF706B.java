package ashish.btech.dsa.cf;

import java.util.Arrays;
import java.util.Scanner;

public class CF706B {

    public static int binarySearch(int[] nums, int target, int leftIndex, int rightIndex) {
        if (leftIndex < rightIndex) {
            int midIndex = leftIndex + (rightIndex - leftIndex) / 2;
            if (nums[midIndex] == target) return midIndex;
            if (nums[midIndex] > target) {
                return binarySearch(nums, target, leftIndex, midIndex - 1);
            } else {
                return binarySearch(nums, target, midIndex + 1, rightIndex);
            }
        } else return leftIndex;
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
                coffeeShops[i] = 1 + CF706B.binarySearch(prices, val, 0, n - 1);
            }
            for (int i : coffeeShops) {
                System.out.println(i);
            }
        }
    }
}
