class Solution {
    public boolean canPartition(int[] nums) {
        int total = 0;
        for (int i : nums) {
            total += i;
        }
        if (total % 2 != 0)
            return false;
        int target = total / 2;
        int n = nums.length;
        int[][] dp = new int[n][target + 1];
        for (int[] row : dp) Arrays.fill(row, -1);
        return solve(nums, target, n - 1, dp) == 1;
    }
    public int solve(int[] nums, int target, int i, int[][] dp) {
        if (target == 0)
            return 1;
        if (i < 0)
            return 0;
        if (dp[i][target] != -1)
            return dp[i][target];
        int take = 0;
        if (nums[i] <= target)
            take = solve(nums, target - nums[i], i - 1, dp);
        int notTake = solve(nums, target, i - 1, dp);
        return dp[i][target] = Math.max(take, notTake);
    }
}
