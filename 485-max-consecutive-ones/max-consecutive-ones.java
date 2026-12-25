class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int c=0;
        int l=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==1){
                l++;
            }else l=0;
            c=Math.max(c,l);

            }
        return c;       

    }
}