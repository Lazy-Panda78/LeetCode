class Solution {
    public int[] twoSum(int[] nums, int target) {
        int i=0;
        int j=nums.length-1;
        int [] arr = new int[2];
        while(i<j){
            //int sum = nums[i] + nums[j] ;
            if(nums[i] + nums[j] > target){ j-- ;}
            else if( nums[i] + nums[j] < target) i++;
            else {
                arr[0]=i+1;
                arr[1]=j+1;
                return arr;
            }           
        }
        return null;
        
    }
}