class Solution {
    public int maxSubArray(int[] nums) {
        if(nums.length == 1 ) return nums[0];
        int max_sum = nums[0];
        //for(int i =0;i<nums.length;i++){
            int sum =0;
            for(int j=0;j<nums.length;j++){
                sum += nums[j];
                max_sum = Math.max(sum , max_sum);
                if(sum < 0){
                    sum = 0;
                }
            }

        //}
        return max_sum;
        
    }
}