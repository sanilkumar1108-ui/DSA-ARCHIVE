class Solution {
    public int lengthOfLIS(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int i = 0; i < nums.length; i++){
            set.add(nums[i]);
        }

        //copy the unique element in the new array and sort them
        int arr[] = new int[set.size()];
        int i = 0;
        for(int num : set){
            arr[i] = num;
            i++;
        }
        Arrays.sort(arr);

        //use lcs on both array
        return lcs(nums, arr);
    }

    private static int lcs(int[] nums, int[] arr){
        int m = nums.length;
        int n = arr.length;
        int dp[][] = new int[m + 1][n + 1];
        //initialize
        for(int i = 0; i < m + 1; i++){
            dp[i][0] = 0;
        }

        for(int i = 0; i < n + 1; i++){
            dp[0][i] = 0;
        }

        //actual solution 
        for(int i = 1; i < m + 1; i++){
            for(int j = 1; j < n + 1; j++){
                //same last char
                if(nums[i - 1] == arr[j - 1]){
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