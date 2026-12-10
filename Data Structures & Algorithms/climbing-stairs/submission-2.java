class Solution {
    public int climbStairs(int n) {
        int[] dp = new int[n+1];
        for(int i=0;i<dp.length;i++){
            dp[i] = -1;
        }
        return solve(dp,n);
    }
    public int solve(int[] dp,int i){
        if(i<0) return 0;
        if(i==0 || i==1) return 1;
        if(dp[i] != -1) return dp[i];
        return dp[i] = solve(dp,i-1)+solve(dp,i-2);
    }
}
