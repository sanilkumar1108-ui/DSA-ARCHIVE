class Solution {
    public int minInsertions(String s) {
        String rev = new StringBuilder(s).reverse().toString();
        return lcs(s, rev);
    }
    private int lcs(String s, String rev){
        int m = s.length();
        int n = rev.length();

        int dp[][] = new int[m + 1][n + 1];

        //initialize
        for(int i = 0; i < m + 1; i++){
            dp[i][0] = 0;
        }

        for(int i = 1; i < n + 1; i++){
            dp[0][i] = 0;
        }

        //actual code
        for(int i = 1; i < m + 1; i++){
            for(int j = 1; j < n + 1; j++){
                //last char same
                if(s.charAt(i - 1) == rev.charAt(j - 1)){
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                }else{
                    dp[i][j] = Math.max(dp[i][j - 1], dp[i - 1][j]);
                }
            }
        }
        return m - dp[m][n];
    }
}