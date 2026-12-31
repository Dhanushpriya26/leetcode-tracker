// Last updated: 12/31/2026, 10:03:41 AM
1class Solution {
2    public int romanToInt(String s) {
3       int res=0;
4       Map<Character,Integer> map=new HashMap<>();
5       map.put('I',1);
6       map.put('V',5);
7       map.put('X',10);
8       map.put('L',50); 
9       map.put('C',100);
10       map.put('D',500);
11       map.put('M',1000);
12       for(int i=0;i<s.length();i++){
13        int cur=map.get(s.charAt(i)); 
14        if(i<s.length()-1 && cur<map.get(s.charAt(i+1))){
15        res-=cur;
16       }else{
17        res+=cur;
18       }
19    }
20       return res;
21    }
22}