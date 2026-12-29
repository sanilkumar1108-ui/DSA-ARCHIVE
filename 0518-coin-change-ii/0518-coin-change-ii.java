class Solution {
    public int change(int amount, int[] coins) {
        int n = coins.length;
        // create table
        // dp[i][j] == max no of ways to get amount j from i items
        int dp[][] = new int[n + 1][amount + 1];
        //initialize
        for(int i = 0; i < n + 1; i++){
            dp[i][0] = 1;
        }
        //we don't need to do it in java as java initialize the int array with 0;
        for(int i = 1; i < amount + 1; i++){
            dp[0][i] = 0;
        }

        //solution
        for(int i = 1; i < n + 1; i++){
            for(int j = 1; j < amount + 1; j++){
                int val = coins[i - 1];
                if(val <= j){//valid
                //choices
                    int include = dp[i][j - val];
                    int skip = dp[i - 1][j];
                    dp[i][j] = include + skip;
                }else{//invalid
                    dp[i][j] = dp[i - 1][j];
                }
            }
        }
        return dp[n][amount];
    }
}