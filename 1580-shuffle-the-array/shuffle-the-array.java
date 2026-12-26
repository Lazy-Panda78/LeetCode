class Solution {
    public int[] shuffle(int[] nums, int n) {
        int a=0;
        int [] arr = new int[2*n];      
        for(int i =0;i<n;i++){
            arr[a++]=nums[i];
            arr[a++]=nums[i+n];
        }
        return arr;
    }
}