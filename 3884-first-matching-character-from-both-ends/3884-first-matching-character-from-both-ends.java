class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();
        int i = 0,j = n-i-1;
        for(i = 0; i <= j ; i++ ){
            if (s.charAt(i) == s.charAt(j)){
                return i;
            }
            j--;
        }
        return -1;
    }
   
}