class Solution {
    public int maxSubArray(int[] nums) {
        if(nums.length == 1) return nums[0];
        int sum = 0;
        int maxSum = Integer.MIN_VALUE;
        for(int i : nums){
            sum += i;
            maxSum = Math.max(sum,maxSum);
            if(sum < 0) sum = 0;
        }
        return maxSum;
    }
}
