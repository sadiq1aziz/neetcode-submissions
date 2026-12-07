class Solution {
    public String longestPalindrome(String s) {
        if (s == null || s.length() == 0) return "";

        char [] arr = s.toCharArray();
        String longestPalindrome = "";
        for (int i = 0 ; i < arr.length; i++){
            String oddPalindrome = checkPalindrome(i, i, arr, s);
            String evenPalindrome = checkPalindrome(i, i+1, arr, s);
            if (oddPalindrome.length() > longestPalindrome.length()){
                longestPalindrome = oddPalindrome;
            }
            if (evenPalindrome.length() > longestPalindrome.length()){
                longestPalindrome = evenPalindrome;
            }
         }
        return longestPalindrome;
        
    }

    public String checkPalindrome(int left, int right, char[] arr, String s){
        while ( left >= 0 && right < arr.length && arr[left] == arr[right]) {
            left--;
            right++;
        }
        left++;
        right--;
        return s.substring(left, right+1);
     }
}
