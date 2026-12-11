class Solution {
    public int coinChange(int[] coins, int amount) {
        int n = coins.length;
        int[][] dp = new int[n][amount + 1];
        for (int[] row : dp) Arrays.fill(row, -1);
        int ans = solve(coins, amount, dp, n - 1);
        if (ans == Integer.MAX_VALUE)
            return -1;
        return ans;
    }
    public int solve(int[] coins, int amount, int[][] dp, int i) {
        if (amount == 0)
            return 0;
        if (i < 0)
            return Integer.MAX_VALUE;
        if (dp[i][amount] != -1)
            return dp[i][amount];
        int take = Integer.MAX_VALUE;
        if (coins[i] <= amount) {
            int res = solve(coins, amount - coins[i], dp, i);
            if (res != Integer.MAX_VALUE)
                take = 1 + res;
        }
        int notTake = solve(coins, amount, dp, i - 1);
        return dp[i][amount] = Math.min(take, notTake);
    }
}
