//Given a non-negative integer x, return the square root of x rounded down to the nearest integer. The returned integer should be non-negative as well. You must not use any built-in exponent function or operator
//Code:
class Solution {
    public int mySqrt(int x) {
       long i = 1;
       while(i*i<=x) {
        i++;
       } 
       return (int) (i-1);
    }
}
