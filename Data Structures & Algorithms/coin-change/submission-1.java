class Solution {
    public int coinChange(int[] coins, int amount) {
        int n = coins.length;
        int[][] dp = new int[n][amount + 1];
        for (int[] row : dp) Arrays.fill(row, -1);
        int ans = solve(coins, amount, n - 1, dp);
        if (ans != Integer.MAX_VALUE)
            return ans;
        return -1;
    }
    public int solve(int[] coins, int amount, int i, int[][] dp) {
        if (i < 0)
            return Integer.MAX_VALUE;
        if (amount == 0)
            return 0;
        if (dp[i][amount] != -1)
            return dp[i][amount];
        int take = Integer.MAX_VALUE;
        int notTake = 0;
        if (coins[i] <= amount) {
            int result = solve(coins, amount - coins[i], i, dp);

            if (result != Integer.MAX_VALUE)
                take = 1 + result;
        }
        notTake = solve(coins, amount, i - 1, dp);
        return dp[i][amount] = Math.min(take, notTake);
    }
}
