class Solution {
    public int coinChange(int[] coins, int amount) {
        int n = coins.length;
        int dp[][] = new int[n + 1][amount + 1];
        //initialize
        for(int i = 0; i < n + 1; i++){
            dp[i][0] = 0;
        }
        for(int i = 1; i < dp[0].length; i++){
            dp[0][i] = Integer.MAX_VALUE;
        }
        //solution
        for(int i = 1; i < n + 1; i++){
            for(int j = 1; j < amount + 1; j++){
                if(coins[i - 1] <= j){//valid
                // if we directly use recursion expression than it cause integer over flow .
                    int include = Integer.MAX_VALUE;
                    if(dp[i][j - coins[i - 1]] != Integer.MAX_VALUE){
                        // 1-> coin selected.. other part -> count coins required (j - coins[i - 1]) amount from i coins
                        include = 1 + dp[i][j - coins[i - 1]];
                    }
                    int skip = dp[i - 1][j];
                    dp[i][j] = Math.min(include, skip);
                }else{//invalid
                    dp[i][j] = dp[i- 1][j];
                }
            }
        }
        return dp[n][amount] == Integer.MAX_VALUE ? -1 : dp[n][amount];
    }
}