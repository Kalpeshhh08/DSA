// An ugly number is a positive integer that is divisible by a, b, or c.

// Given four integers n, a, b, and c, return the nth ugly number.

class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        int count = 0 ;
        int num = 0;
        for(int i = a ; count < n ; i++){
            if( i%a == 0 || i%b == 0 || i%c == 0){
                count ++;
            }
            num = i ;
        }
        return num;
    }
}