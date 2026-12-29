// Last updated: 12/29/2026, 9:48:15 AM
1class Solution {
2    public int numSubarrayProductLessThanK(int[] nums, int k) {
3        if (k <= 1) {
4            return 0;
5        }
6        int l = 0;
7        int r = 0;
8        int p = 1;
9        int count = 0;
10        while (r < nums.length) {
11            p *= nums[r];
12            while (p >= k) {
13                p /= nums[l++];
14            }
15            count += 1 + (r - l);
16            r++;
17        }
18        return count;
19    }
20}