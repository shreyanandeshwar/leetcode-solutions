class Solution {
    public String reverseWords(String s) {
        StringBuilder result = new StringBuilder(s);
        int start = 0;
        for(int i=0;i<=s.length();i++){
            if(i == s.length() || s.charAt(i) == ' '){
                int left = start;
                int right = i-1;
                while(left < right){
                    char temp = result.charAt(left);
                    result.setCharAt(left,result.charAt(right));
                    result.setCharAt(right,temp);
                    left++;
                    right--;
                }
                start = i+1;
            }
        }
        return result.toString();
    }
}