class Solution {
    public int secondHighest(String s) {
        int largest = -1;
        int second = -1;
        for(int i = 0; i < s.length(); i++){
            char word = s.charAt(i);
            if(Character.isDigit(word) && word - '0' != largest){
                int digit = word - '0';
                if(digit > largest){
                    second = largest;
                    largest = word - '0';
                }

                else if(digit > second && largest > digit){
                    second = digit;
                }
                
            }
        }
        return second;
    }
}