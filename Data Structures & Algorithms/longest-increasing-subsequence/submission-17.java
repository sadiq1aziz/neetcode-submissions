class Solution {
    public int lengthOfLIS(int[] nums) {
        if (nums == null || nums.length == 0)return 0;

        int[] dp = new int[nums.length+1];
        // init dp with sequence as 1
        Arrays.fill(dp, 1);
        // maxLen init to 1
        int maxLen = 1;
        for (int i = 1 ; i < nums.length; i++){
            for (int j = 0; j < i; j++){
                if (nums[j] < nums[i]){
                    dp[i] = Math.max(dp[i], dp[j]+1);
                }
            }
            maxLen = Math.max(dp[i], maxLen);
        }
        return maxLen;
    }
}
