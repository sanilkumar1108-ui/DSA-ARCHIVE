class Solution {
    public boolean canPartition(int[] nums) {
        int m = nums.length;
        int sum = 0;
        for(int i = 0; i < nums.length; i++){
            sum += nums[i];
        }
        if(sum % 2 != 0){
            return false;
        }
        int target = sum / 2;

        boolean dp[][] = new boolean[m + 1][target + 1];

        //initialize 
        for(int i = 0; i < m + 1; i++){
            dp[i][0] = true;
        }

        for(int j = 1; j < target + 1; j++){
            dp[0][j] = false;
        }

        for(int i = 1; i< m + 1; i++){
            for(int j = 1; j < target + 1; j++){
                //include
                if(nums[i - 1] <= j && dp[i - 1][j - nums[i - 1]] == true){
                    dp[i][j] = true;
                }

                //exclude
                if(dp[i - 1][j] == true){
                    dp[i][j] = true;
                }
            }
        }
        return dp[m][target];
    }
}