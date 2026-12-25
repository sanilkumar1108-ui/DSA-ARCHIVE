class Solution {
    public int change(int amount, int[] coins) {
        //better approach in term of space
        int dp[] = new int[amount + 1];
        dp[0] = 1;

        for(int coin : coins){
            for(int i = coin; i < amount + 1; i++){
                if(coin <= i){
                    //      include coin + skip part
                    dp[i] = dp[i - coin] + dp[i];
                }
            }
        }
        return dp[amount];
    }
}