// Last updated: 12/31/2026, 11:10:49 AM
1class Solution {
2    public boolean checkStraightLine(int[][] coordinates) {
3
4        int x1 = coordinates[0][0];
5        int y1 = coordinates[0][1];
6
7        int x2 = coordinates[1][0];
8        int y2 = coordinates[1][1];
9
10        for (int i = 2; i < coordinates.length; i++) {
11
12            int x3 = coordinates[i][0];
13            int y3 = coordinates[i][1];
14
15            if ((y2 - y1) * (x3 - x1) !=
16                (y3 - y1) * (x2 - x1)) {
17                return false;
18            }
19        }
20
21        return true;
22    }
23}