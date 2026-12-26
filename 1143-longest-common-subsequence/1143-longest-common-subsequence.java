class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        int m = text1.length(); 
        int n = text2.length();

        // dp[i][j] means -> i length ka str1 and j length ka str2 ke lcs ki value
        int dp[][] = new int[m + 1][n + 1];
        //base case if any of string empty (or 0) than its length = 0
        //we don't need to do that as in java array always initialize with 0;
        for(int i = 0; i < m+1; i++){
            dp[i][0] = 0;
        }
        for(int j = 1; j < n + 1; j++){
            dp[0][j] = 0;
        }
        for(int i = 1; i < m + 1; i++){
            for(int j = 1; j < n + 1; j++){
                //same last char 
                if(text1.charAt(i - 1) == text2.charAt(j - 1)){
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                }else{//diff last char
                    int case1 = dp[i - 1][j];
                    int case2 = dp[i][j - 1];
                    dp[i][j] = Math.max(case1, case2);
                }
            }
        }
        return dp[m][n];
    }
}