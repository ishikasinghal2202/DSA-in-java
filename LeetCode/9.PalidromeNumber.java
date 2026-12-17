//Given an integer x, return true if x is a palindrome, and false otherwise.
//Code:
class Solution {
    public boolean isPalindrome(int x) {
        if (x < 0) {
            return false;
        }

        int original = x;
        long reverse = 0;

        while (x > 0) {
            int digit = x % 10;
            reverse = reverse * 10 + digit;
            x = x / 10;
        }

        if (reverse == original) {
            return true;
        }
        else {
            return false;
        }
    }
}
