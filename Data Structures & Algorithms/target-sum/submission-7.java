class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int n = nums.length;
        int total = 0;
        for (int i : nums) {
            total += i;
        }
        if (total + target < 0 || (total + target) % 2 != 0)
            return 0;
        target = (total + target) / 2;
        int[][] dp = new int[n][target + 1];
        for (int[] row : dp) Arrays.fill(row, -1);
        return solve(nums, target, n - 1, dp);
    }
    public int solve(int[] nums, int target, int i, int[][] dp) {
        if (i == 0) {
            if (target == 0 && nums[0] == 0)
                return 2;
            if (target == 0 || nums[0] == target)
                return 1;
            return 0;
        }
        if (dp[i][target] != -1)
            return dp[i][target];
        int take = 0;
        if (nums[i] <= target)
            take = solve(nums, target - nums[i], i - 1, dp);
        int notTake = solve(nums, target, i - 1, dp);
        return dp[i][target] = take + notTake;
    }
}
