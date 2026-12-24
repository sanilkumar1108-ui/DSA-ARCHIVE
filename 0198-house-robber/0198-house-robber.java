class Solution {
    public int rob(int[] nums) {
        if(nums.length == 0) return 0;
        int[] dp = new int[nums.length];
        Arrays.fill(dp, -1);
        return help(nums, nums.length - 1, dp);
    }
    private int help(int[] nums, int i, int[] dp){
        if(i == 0){
            dp[i] = nums[i];
            return dp[i];
        }
        if(i < 0){
            return 0;
        }
        if(dp[i] != -1){
            return dp[i];
        }
        
        //include
        int ans1 = nums[i] + help(nums, i - 2, dp); 
        //exclude
        int ans2 = help(nums, i - 1, dp);

        dp[i] = Math.max(ans1, ans2);
        return dp[i];
    }
}