class Solution {
    public int[] getConcatenation(int[] nums) {
        int len = nums.length;        
        int [] arr = new int[2*len] ;
        for(int i =0;i<len;i++){
            arr[i]=nums[i];
        }
        for(int n=len;n<2*len;n++){
            arr[n]=nums[n-len];
        }
        return arr;

        
    }
}