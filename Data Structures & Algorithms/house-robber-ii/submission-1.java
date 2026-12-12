class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        if (n == 1)
            return nums[0];
        int[] dp1 = new int[n];
        Arrays.fill(dp1, -1);
        int case1 = solve(nums, dp1, 0, n - 2);
        int[] dp2 = new int[n];
        Arrays.fill(dp2, -1);
        int case2 = solve(nums, dp2, 1, n - 1);
        return Math.max(case1, case2);
    }
    public int solve(int[] nums, int[] dp, int start, int end) {
        if (end < start)
            return 0;
        if (end == start)
            return nums[start];
        if (dp[end] != -1)
            return dp[end];
        int take = nums[end] + solve(nums, dp, start, end - 2);
        int notTake = solve(nums, dp, start, end - 1);
        return dp[end] = Math.max(take, notTake);
    }
}
