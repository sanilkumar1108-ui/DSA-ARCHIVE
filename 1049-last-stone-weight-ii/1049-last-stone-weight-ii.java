class Solution {
    public int lastStoneWeightII(int[] stones) {
        int m = stones.length;
        int sum = 0;
        for(int stone : stones){
            sum += stone;
        }
        /// We divide the total sum into two nearly equal subsets.
        // The goal is to make their sum difference as small as possible.
        // Therefore, we only need to find a subset whose sum is
        // as close as possible to sum / 2 without exceeding it.
        int target = sum / 2;

        boolean dp[][] = new boolean[m + 1][target + 1];

        for(int i = 0; i < m + 1; i++){
            dp[i][0] = true;
        }

        for(int j = 1; j< target + 1; j++){
            dp[0][j] = false;
        }

        for(int i = 1; i < m + 1; i++){
            for(int j = 1; j < target + 1; j++){
                int v = stones[i - 1];

                if(v <= j && dp[i - 1][j - v] == true){
                    dp[i][j] = true;
                }

                if(dp[i - 1][j]== true){
                    dp[i][j] = true;
                }
            }
        }
        // Find the largest achievable subset sum not exceeding target.
        // The remaining weight is the difference between the two subsets. 
        for(int i = target; i >= 0; i--){
            if(dp[m][i] == true){
                //2*i = we use two stones for collide
                return sum - 2*i;
            }
        }
        return 0;
    }
}