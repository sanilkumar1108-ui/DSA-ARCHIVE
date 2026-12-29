class Solution {
    public boolean isPalindrome(int x) {
       if(x < 0) return false;
       int num = x;
       int rev = 0;
       while(num > 0){
         int unitDigit = num % 10;
         num = num/10;
         rev = rev*10 + unitDigit;
       } 
       return x == rev;
    }
}