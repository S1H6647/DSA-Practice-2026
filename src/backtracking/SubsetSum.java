package backtracking;

import java.util.ArrayList;

public class SubsetSum {
    static void main() {
        int[] nums = {5, 7, 10, 12, 15, 18, 20};
        int target = 35;

        findSubset(nums, target);
    }

    static void findSubset(int[] nums, int target) {
        backtrack(nums, 0, target, 0, new ArrayList<>());
    }

    static void backtrack(int[] nums, int index, int target, int sum, ArrayList<Integer> chosen) {
        if (sum == target) {
            System.out.println(chosen);
            return;
        }

        // Bounding condition
        if (sum > target || index == nums.length) return;

        // Include case:
        chosen.add(nums[index]);
        backtrack(nums, index + 1, target, sum + nums[index], chosen);
        chosen.removeLast();

        // Exclude case:
        backtrack(nums, index + 1, target, sum, chosen);
    }
}