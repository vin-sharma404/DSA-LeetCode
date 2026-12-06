class Solution {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int m=obstacleGrid.length;
        int n=obstacleGrid[0].length;
        if(obstacleGrid[0][0]==1){
            return 0;
        }
        int[][] dp = new int[m+1][n+1];
        for(int i=0;i<=m;i++){
            Arrays.fill(dp[i],-1);
        }

        return recur(m,n, obstacleGrid, dp);
    }
    public int recur(int m, int n, int[][] obstacleGrid, int[][] dp){
        if(m==0 || n==0){
            dp[m][n] = 0;
            return 0;
        }
        if(obstacleGrid[m-1][n-1]==1){
            dp[m][n] = 0;
            return 0;
        }
        if(m==1 && n==1){
            dp[m][n] = 1;
            return 1;
        }
        if(dp[m][n]!=-1){
            return dp[m][n];
        }
        int ways = recur(m-1,n,obstacleGrid,dp) + recur(m,n-1,obstacleGrid,dp);
        dp[m][n]= ways;
        return ways;
    }
}