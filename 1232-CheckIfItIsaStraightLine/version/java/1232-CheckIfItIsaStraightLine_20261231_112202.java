// Last updated: 12/31/2026, 11:22:02 AM
1class Solution 
2{
3    public boolean checkStraightLine(int[][] coordinates) 
4    {
5        int x1 = coordinates[0][0];
6        int y1 = coordinates[0][1];
7        int x2 = coordinates[1][0];
8        int y2 = coordinates[1][1];
9        for(int i = 2 ; i < coordinates.length ; i++)
10        {
11            int x3 = coordinates[i][0];
12            int y3 = coordinates[i][1];
13            if(((y3 - y1) * (x2 - x1)) != ((y2 - y1) *(x3 - x1)))
14            {
15                return false;
16            }
17        }
18        return true;
19    }
20}