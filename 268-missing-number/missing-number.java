class Solution {
    public int missingNumber(int[] nums) {
        int sum =0;
        int max=0;
        for(int i =1;i<=nums.length;i++){
            max = max + i;
            sum = sum + nums[i-1];
        }
        return max-sum;
        
    }
}