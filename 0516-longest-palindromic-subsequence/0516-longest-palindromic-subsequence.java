class Solution {
    public int longestPalindromeSubseq(String s) {
        String rev = new StringBuilder(s).reverse().toString();
        return lcs(s, rev);
    }
    private int lcs(String s, String t){
        int m = s.length();
        int n = t.length();

        int dp[][] = new int[m + 1][n + 1];

        //initialize
        for(int i = 0; i <= m; i++){
            dp[i][0] = 0;
        }

        for(int i = 0; i <= n; i++){
            dp[0][i] = 0;
        }

        //actual solution
        for(int i = 1; i <= m; i++){
            for(int j = 1; j <= n; j++){
                //last char same
                if(s.charAt(i - 1) == t.charAt(j - 1)){
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                }
                //diff last char
                else{
                    int case1 = dp[i - 1][j];
                    int case2 = dp[i][j - 1];
                    dp[i][j] = Math.max(case1, case2);
                }
            }
        }
        return dp[m][n];
    }
}