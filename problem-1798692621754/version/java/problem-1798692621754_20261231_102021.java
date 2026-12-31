// Last updated: 12/31/2026, 10:20:21 AM
1public class Solution {
2    public boolean isPowerOfThree(int n) {
3        int maxPowerOf3 = 1162261467; 
4        return n > 0 && maxPowerOf3 % n == 0;
5    }
6}