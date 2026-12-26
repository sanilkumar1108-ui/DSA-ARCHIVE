class Solution {
    public int rob(int[] nums) {
        if (nums.length == 1) return nums[0];
        int case1 = help(nums, 0, nums.length - 2);
        int case2 = help(nums, 1, nums.length - 1);
        return Math.max(case1, case2);
    }
    private int help(int nums[], int st, int end){
        int n = end - st + 1;
        int dp[] = new int[n + 1];
        dp[0] = 0;
        dp[1] = nums[st];
        for(int i = 2; i < n + 1; i++){
            int include = dp[i - 2] + nums[st + i - 1];
            int skip = dp[i - 1];
            dp[i] = Math.max(include, skip);
        }
        return dp[n];
    }
}