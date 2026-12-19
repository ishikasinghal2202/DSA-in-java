//Given an integer num, repeatedly add all its digits until the result has only one digit, and return it.
//Code:
class Solution {
    public int addDigits(int num) {
        while (num >= 10) {
            int sum = 0;
            while (num > 0) {
                int digit = num % 10;
                sum = sum + digit;
                num = num / 10;
            }
            num = sum;
        }

        return num;
    }
}
