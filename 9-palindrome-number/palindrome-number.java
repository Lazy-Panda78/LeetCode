class Solution {
    public boolean isPalindrome(int x) {
        int dup=x;
        int rem =0;
        while(x>0){
            int dig=x%10;
            rem = rem * 10 + dig;
            x=x/10;
        }
        if(rem == dup) return true;
        else return false;
        
    }
}