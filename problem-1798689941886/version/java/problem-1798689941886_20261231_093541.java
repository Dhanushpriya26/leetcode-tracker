// Last updated: 12/31/2026, 9:35:41 AM
1class Solution {
2    public int reverse(int x) {
3        int rev=0;
4        while(x!=0){
5             int digit=x%10;
6            if(rev>Integer.MAX_VALUE/10||rev<Integer.MIN_VALUE/10){
7                return 0;
8            }
9            rev=rev*10+digit;
10                x=x/10;
11        }
12        return rev;
13    }
14}