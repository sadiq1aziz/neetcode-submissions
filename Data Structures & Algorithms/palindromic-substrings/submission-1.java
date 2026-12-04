class Solution {
    public int countSubstrings(String s) {
        if (s == null || s.length() == 0) return 0;

        char[] ch = s.toCharArray();
        int count = 0;
        for (int i = 0 ; i < ch.length; i++){
            count += checkPalindrome(ch, i, i);
            count += checkPalindrome(ch, i, i+1);  
        }
        return count;
    
    }

    public int checkPalindrome(char[] arr, int left, int right){
        int count = 0;
        while (left >= 0 && right < arr.length && arr[left] == arr[right]){
            left--;
            right++;
            count++;
        }
        return count;
    }
}
