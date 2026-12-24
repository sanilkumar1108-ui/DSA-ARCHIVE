class Solution {
    public boolean canJump(int[] nums) {
        int dp[] = new int[nums.length];
        Arrays.fill(dp, -1);
        return helpJump(nums, 0, dp);
    }
    private boolean helpJump(int[] nums, int currPos, int dp[]){
        if(currPos >= nums.length - 1){
            return true;
        }
        if(dp[currPos] != -1){
            return dp[currPos] == 1;
        }
        for(int i = 1; i <= nums[currPos]; i++){
            if(helpJump(nums, currPos + i, dp)){
                dp[currPos] = 1;
                return true;
            }
        }
        dp[currPos] = 0;
        return false;
    }
}