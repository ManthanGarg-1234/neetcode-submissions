class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        int idx1 = text1.length();
        int idx2 = text2.length();
        int[][] dp = new int[idx1][idx2];
        for (int[] row : dp) Arrays.fill(row, -1);
        return solve(text1, text2, idx1 - 1, idx2 - 1, dp);
    }
    public int solve(String text1, String text2, int i, int j, int[][] dp) {
        if (i < 0 || j < 0)
            return 0;
        if (dp[i][j] != -1)
            return dp[i][j];
        if (text1.charAt(i) == text2.charAt(j))
            return 1 + solve(text1, text2, i - 1, j - 1, dp);
        return dp[i][j] =
                   Math.max(solve(text1, text2, i - 1, j, dp), solve(text1, text2, i, j - 1, dp));
    }
}
