class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int n = nums.length;
        int sum = 0;
        for (int i : nums) {
            sum += i;
        }
        if (sum + target < 0 || (sum + target) % 2 != 0)
            return 0;
        int newTarget = (sum + target) / 2;
        int[][] dp = new int[n][newTarget + 1];
        for (int[] row : dp) Arrays.fill(row, -1);
        return solve(nums, newTarget, dp, n - 1);
    }
    public int solve(int[] nums, int newTarget, int[][] dp, int i) {
        if (i == 0) {
            if (newTarget == 0 && nums[0] == 0)
                return 2;
            if (newTarget == 0 || nums[0] == newTarget)
                return 1;
            return 0;
        }
        if (dp[i][newTarget] != -1)
            return dp[i][newTarget];
        int take = 0;
        if(nums[i] <= newTarget) take = solve(nums, newTarget - nums[i], dp, i - 1);
        int notTake = solve(nums, newTarget, dp, i - 1);
        return dp[i][newTarget] = take + notTake;
    }
}
