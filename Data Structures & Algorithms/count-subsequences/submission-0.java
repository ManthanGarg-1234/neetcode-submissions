class Solution {
    public int numDistinct(String s, String t) {
        int n = s.length();
        int m = t.length();
        int[][] dp = new int[n + 1][m + 1];
        for (int[] row : dp) Arrays.fill(row, -1);
        return solve(s, t, n - 1, m - 1, dp);
    }
    public int solve(String s, String t, int i, int j, int[][] dp) {
        if (j < 0)
            return 1;
        if (i < 0)
            return 0;
        if (dp[i][j] != -1)
            return dp[i][j];
        int take = 0;
        if (s.charAt(i) == t.charAt(j)) {
            take = solve(s, t, i - 1, j - 1, dp);
        }
        int notTake = solve(s, t, i - 1, j, dp);
        return dp[i][j] = take + notTake;
    }
}
