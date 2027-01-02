class Solution {
    public int secondHighest(String s) {
        int largest = -1;
        int secondLargest = -1;
        //traverse characters
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            //check whether a character is a digit
            if(Character.isDigit(ch)){
                //convert character to digit
                int digit = ch - '0';
                if(digit > largest){
                    secondLargest = largest;
                    largest = digit;
                }
                else if(digit < largest && digit > secondLargest){
                    secondLargest = digit;
                }
            }
        }
        return secondLargest;
    }
}