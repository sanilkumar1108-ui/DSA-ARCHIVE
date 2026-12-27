// find lcs than subract the value with both of them and add the ans.
class Solution {
    public int minDistance(String word1, String word2) {
        int m = word1.length();
        int n = word2.length();
        
        int dp[][] = new int[m + 1][n + 1];
        //initialize
        for(int i = 0; i < m + 1; i++){
            dp[i][0] = 0;
        }

        for(int i = 0; i < n + 1; i++){
            dp[0][i] = 0;
        }

        //actual sol
        for(int i = 1; i < m + 1; i++){
            for(int j = 1; j < n + 1; j++){
                //last char same
                if(word1.charAt(i - 1) == word2.charAt(j - 1)){
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                }
                //last char diff
                else{
                    int case1 = dp[i-1][j];
                    int case2 = dp[i][j-1];
                    dp[i][j] = Math.max(case1, case2);
                }
            }
        }

        int ans = (m - dp[m][n]) + (n - dp[m][n]);
        return ans;
    }
}