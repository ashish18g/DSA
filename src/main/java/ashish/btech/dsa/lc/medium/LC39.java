package ashish.btech.dsa.lc.medium;

import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

public class LC39 {
    public void backtrack(
            int[] candidates, int start, int remaining, List<Integer> path, List<List<Integer>> finalList) {
        if (remaining == 0) {
            finalList.add(new ArrayList<>(path));
            return;
        }

        for (int j = start; j < candidates.length; j++) {
            int val = candidates[j];
            if (val > remaining) break;
            path.add(val);
            backtrack(candidates, start, remaining - val, path, finalList);
            path.remove(path.size() - 1);
        }
    }

    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> finalList = new ArrayList<>();
        List<Integer> path = new ArrayList<Integer>();
        backtrack(candidates, 0, target, path, finalList);
        return finalList;
    }

    public static void main(String[] args) {
        int[] nums = new int[] {2, 3, 5};
        LC39 bah = new LC39();
        List<List<Integer>> bruh = bah.combinationSum(nums, 8);
        System.out.println("hi");
    }
}
