class Solution {
    public int change(int amount, int[] coins) {
        int n = coins.length;
        int[][] dp = new int[n][amount + 1];
        for (int[] row : dp) Arrays.fill(row, -1);
        int ans = solve(coins, amount, n - 1, dp);
        return ans;
    }
    public int solve(int[] coins, int amount, int i, int[][] dp) {
        if (i < 0)
            return 0;
        if (amount == 0)
            return 1;
        if (dp[i][amount] != -1)
            return dp[i][amount];
        int take = 0;
        int notTake = 0;
        if (coins[i] <= amount) {
            take = solve(coins, amount - coins[i], i, dp);
        }
        notTake = solve(coins, amount, i - 1, dp);
        return dp[i][amount] = take + notTake;
    }
}
