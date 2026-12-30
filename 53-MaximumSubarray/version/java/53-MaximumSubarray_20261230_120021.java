// Last updated: 12/30/2026, 12:00:21 PM
1class Solution {
2    public int maxSubArray(int[] nums) {
3        int sum=0;
4        int left=0;
5        int max=Integer.MIN_VALUE;
6        for(int right=0;right<nums.length;right++){
7            sum+=nums[right];
8            max=Math.max(sum,max);
9            if(sum<0){
10                left=right+1;
11                sum=0;
12            }
13        }
14        return max;
15    }
16}