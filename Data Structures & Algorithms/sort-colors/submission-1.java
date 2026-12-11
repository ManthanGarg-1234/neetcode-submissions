class Solution {
    public void sortColors(int[] nums) {
        // Arrays.sort(nums);

        // int cnt1 = 0;
        // int cnt0 = 0;
        // int cnt2 = 0;
        // for (int i : nums) {
        //     if (i == 0)
        //         cnt0++;
        //     else if (i == 1)
        //         cnt1++;
        //     else
        //         cnt2++;
        // }
        // for (int i = 0; i < cnt0; i++) {
        //     nums[i] = 0;
        // }
        // for (int i = cnt0; i < cnt0 + cnt1; i++) {
        //     nums[i] = 1;
        // }
        // for (int i = cnt0 + cnt1; i < nums.length; i++) {
        //     nums[i] = 2;
        // }

        int low = 0;
        int mid = 0;
        int high = nums.length -1;
        while(mid <= high){
            if(nums[mid] == 1) mid++;
            else if(nums[mid] == 0){
                // swap low and mid position elements
                int temp = nums[low];
                nums[low] = nums[mid];
                nums[mid] = temp;
                low++;
                mid++;
            }
            else{
                int temp = nums[mid];
                nums[mid] = nums[high];
                nums[high] = temp;
                high--;
            }
        }

    }
}