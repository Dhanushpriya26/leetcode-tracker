// Last updated: 12/31/2026, 10:08:05 AM
1class Solution {
2    public int addDigits(int num) {
3       if(num==0){
4        return 0;
5       }
6       else if(num%9==0){
7        return 9;
8       }else{
9        return num % 9;
10       }
11    }
12}