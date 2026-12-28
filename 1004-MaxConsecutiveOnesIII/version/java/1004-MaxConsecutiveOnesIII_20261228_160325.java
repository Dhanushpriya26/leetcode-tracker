// Last updated: 12/28/2026, 4:03:25 PM
1class Solution {
2    public int longestOnes(int[] nums, int k) {
3        int l=0;
4        int max=0;
5        int zeros=0;
6        for(int r=0;r<nums.length;r++){
7            if(nums[r]==0){
8                zeros++;
9            }
10            if(zeros>k){
11                if(nums[l]==0){
12                    zeros--;
13                }
14                   l++;
15            }
16                max=Math.max(max,r-l+1);
17        }
18        return max;
19    }
20}