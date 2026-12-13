class Solution {
    public boolean canPartition(int[] nums) {
        int sum = 0;
        for (int i : nums) {
            sum += i;
        }
        if(sum % 2 != 0) return false;
        int target = sum / 2;
        int n = nums.length;
        Boolean[][] dp = new Boolean[n][target + 1];
        return solve(nums, target, n - 1, dp);
    }
    public boolean solve(int[] nums, int target, int i, Boolean[][] dp) {
        if (target == 0)
            return true;
        if (i == 0)
            return target == nums[0];
        if(dp[i][target] != null) return dp[i][target];
        boolean take = false;
        if(nums[i] <= target) take = solve(nums,target-nums[i],i-1,dp);
        boolean notTake = solve(nums,target,i-1,dp);
        return dp[i][target] = take || notTake;
    }
}
