// Last updated: 12/31/2026, 10:21:22 AM
1public class Solution {
2    public boolean isPowerOfThree(int n) {
3        if(n==1){
4            return true;
5        }else if(n<=0 || n%3!=0){
6            return false;
7        }
8             return isPowerOfThree(n/3);
9    }
10}