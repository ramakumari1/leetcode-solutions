class Solution {
    public boolean isPalindrome(String s) {
       int n=s.length();
       String st=s.toLowerCase();
       int i=0;
       int j=n-1;
       while(i<j){
         while(i<j && !Character.isLetterOrDigit(st.charAt(i))){
            i++;
         }
         while(i<j && !Character.isLetterOrDigit(st.charAt(j))){
            j--;
         }
         if(st.charAt(i)!=st.charAt(j)){
            return false;
         }
         i++;
         j--;
       }
       return true;
    }
}
