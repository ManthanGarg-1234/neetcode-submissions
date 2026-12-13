class Solution {
    public int lengthOfLIS(int[] nums) {
        int n = nums.length;
        int[][] dp = new int[n][n + 1];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }
        return lis(nums, 0, -1, dp);
    }
    public int lis(int[] nums, int i, int prev, int[][] dp) {
        if (i == nums.length)
            return 0;
        if (dp[i][prev + 1] != -1)
            return dp[i][prev + 1];
        int take = 0;
        if (prev == -1 || nums[i] > nums[prev]) {
            take = 1 + lis(nums, i + 1, i, dp);
        }
        int notTake = lis(nums, i + 1, prev, dp);
        return dp[i][prev + 1] = Math.max(take, notTake);
    }
}
