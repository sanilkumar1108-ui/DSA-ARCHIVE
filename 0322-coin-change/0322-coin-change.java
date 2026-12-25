class Solution {
    public int coinChange(int[] coins, int amount) {
        // better approach in term of space;
        int dp[] = new int[amount + 1];
        //initially it filled with "amount + 1" it means we can't generate the amount.
        Arrays.fill(dp, amount + 1);

        dp[0] = 0;
        for(int i = 1; i < amount + 1; i++){
            for(int coin : coins){
                if(i - coin >= 0){
                    dp[i] = Math.min(dp[i], 1 + dp[i - coin]);
                }
            }
        }

        return dp[amount] == amount + 1 ? -1 : dp[amount];
    }
}