class Solution {
    public int myAtoi(String s) {
        int i = 0;
        int n = s.length();
        //skip leading spaces
        while(i < n && s.charAt(i) == ' '){
            i++;
        }
        //check sign
        int sign = 1;
        if(i < n && (s.charAt(i) == '+' || s.charAt(i) == '-')){
            if(s.charAt(i) == '-'){
                sign = -1;
            }
            i++;
        }
        //convert digits
        long result = 0;
        while(i < n && Character.isDigit(s.charAt(i))){
            int digit = s.charAt(i) - '0';
            result = result * 10 + digit;
            if(result * sign > Integer.MAX_VALUE){
                return Integer.MAX_VALUE;
            }
            if(result * sign < Integer.MIN_VALUE){
                return Integer.MIN_VALUE;
            }
            i++;
        }
        return (int)(result*sign);
    }
}