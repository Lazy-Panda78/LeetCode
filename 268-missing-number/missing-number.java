class Solution {
    public int missingNumber(int[] nums) {
        int n= nums.length;
        int sum =0;
        int max=0;
        //int max=n*(n+1)/2;
        for(int i =1;i<=n;i++){
            max = max + i;
            sum = sum + nums[i-1];
        }
        return max-sum;
        
    }
}