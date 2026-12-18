class Solution {
    public String convertToTitle(int columnNumber) {
        StringBuilder result = new StringBuilder();
        while(columnNumber > 0){
            columnNumber--;
            int remainder = columnNumber % 26;
            char ch = (char)('A' + remainder);
            result.append(ch);
            columnNumber = columnNumber/26;
        }
        return result.reverse().toString();
    }
}
/*ex: columnNumber = 28
    columnNumber--;
// 28 - 1 = 27

remainder = 27 % 26;
// 1

ch = 'A' + 1;
// B

columnNumber = 27 / 26;
// 1
Result: "B"
    columnNumber--;
// 1 - 1 = 0

remainder = 0 % 26;
// 0

ch = 'A' + 0;
// A

columnNumber = 0 / 26;
// 0
Result: "BA"
    result.reverse();
AB*/
