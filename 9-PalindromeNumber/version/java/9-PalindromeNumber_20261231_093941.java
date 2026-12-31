// Last updated: 12/31/2026, 9:39:41 AM
1class Solution {
2    public boolean isPalindrome(int x) {
3        if(x<0){
4            return false;
5        }
6        int rev=0;
7        int ori=x;
8        while(x>0){
9            int digit=x%10;
10            rev=rev*10+digit;
11            x=x/10;
12        }
13        return ori==rev;
14    }
15}
16
17
18
19