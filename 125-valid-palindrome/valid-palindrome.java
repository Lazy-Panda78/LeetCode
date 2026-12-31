class Solution {
    public boolean isPalindrome(String s) {
        String st="";
        for( char c : s.toCharArray()){
            if (Character.isLetterOrDigit(c)) {
                st = st + Character.toLowerCase(c);
            }
        }
        String rev = new StringBuilder(st).reverse().toString();
        if(st.equals(rev)){
            return true;
        }else return false;
        
    }
}