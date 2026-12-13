class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int[][] dp = new int[n][2];
        for (int[] row : dp) Arrays.fill(row, -1);
        return solve(prices, dp, 0, 1);
    }
    public int solve(int[] nums, int[][] dp, int i, int buy) {
        if (i >= nums.length)
            return 0;
        if (dp[i][buy] != -1)
            return dp[i][buy];
        if (buy == 1) {
            int buyStock = -nums[i] + solve(nums, dp, i + 1, 0);
            int skip = solve(nums, dp, i + 1, 1);
            return dp[i][buy] = Math.max(buyStock, skip);
        } else {
            int sellStock = nums[i] + solve(nums, dp, i + 2, 1);
            int skip = solve(nums, dp, i + 1, 0);
            return dp[i][buy] = Math.max(sellStock, skip);
        }
    }
}
