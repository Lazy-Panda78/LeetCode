class Solution {
    public boolean isPalindrome(int x) {
        int dup=x;
        int rem =0;
        while(x>0){
            int res=x%10;
            x=x/10;
            rem = rem * 10 + res;
        }
        if(rem == dup) return true;
        else return false;
        
    }
}