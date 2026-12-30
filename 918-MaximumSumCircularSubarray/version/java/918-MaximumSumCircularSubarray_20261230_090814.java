// Last updated: 12/30/2026, 9:08:14 AM
1class Solution {
2    public int maxSubarraySumCircular(int[] nums) {
3        int min=nums[0];
4        int max=nums[0];
5        int curmin=nums[0];
6        int curmax=nums[0];
7        int tot=nums[0];
8        for(int i=1;i<nums.length;i++){
9            tot+=nums[i];
10            curmin=Math.min(nums[i],nums[i]+curmin);
11            min=Math.min(min,curmin);
12            curmax=Math.max(nums[i],nums[i]+curmax);
13            max=Math.max(max,curmax);
14        }
15        if(max<0){
16            return max;
17        }
18        return Math.max(max,tot-min);
19    }
20}