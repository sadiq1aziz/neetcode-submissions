class Solution {
    public int coinChange(int[] coins, int amount) {
        if (coins == null || coins.length == 0 || amount == 0) return 0;
        // amount is capped at an upper limit
        int[] dp = new int[amount+1];
        // init dp
        Arrays.fill(dp, amount+1); 
        dp[0] = 0;
        // dp[i] -> contains min number of coins to reach amount
        for (int coin : coins){
            for (int i = coin; i <= amount; i++){
                dp[i] = Math.min(dp[i], dp[i-coin]+1);
            }
        }

        return dp[amount] == amount+1 ? -1 : dp[amount];
    }
}
