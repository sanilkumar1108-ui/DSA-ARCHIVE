class Solution {
    public int rob(int[] nums) {
        //here, one box describe how many house we have to rob 0 = 0 house and 3 = 3 house to rob
        int[] dp = new int[nums.length + 1];
        dp[0] = 0;
        dp[1] = nums[0];
        int max = dp[1]; 
        for(int i = 2; i < dp.length; i++){
            //choose home to rob
            int include = dp[i - 2] + nums[i - 1];
            //skip this home 
            int exclude = dp[i - 1];
            dp[i] = Math.max(include, exclude);
            max = Math.max(max, dp[i]);
        }
        return max;
    }
}