class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        if (s == null || wordDict == null || s.length() == 0 || wordDict.size() == 0) return false;

        Set<String> set = new HashSet<>(wordDict);
        // dp[0..s-1] -> index @ which string can be segmented
        boolean[] dp = new boolean[s.length()+1];
        // 0 1 2 3 4 5 6 7 8
        // n e e t c o d e  
        // t f f f t f f f t
        // dp init
        dp[0] = true;

        for (int i = 1; i <= s.length(); i++){
            for (int j = 0; j < i; j++){
                String str = s.substring(j, i);
                if (dp[j] && set.contains(str)){
                    dp[i] = true;
                }
            }
        }
        return dp[s.length()];
    }
}
