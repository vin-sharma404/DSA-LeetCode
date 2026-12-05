class Solution {
    public int longestPalindromeSubseq(String s) {
        String rev = new StringBuilder(s).reverse().toString();
        return longestCommonSubsequence(s,rev);

    }
    public int longestCommonSubsequence(String s, String rev){
        int n=s.length();
        int m=rev.length();
        int[][] dp= new int[n+1][m+1];
        for(int i=0;i<n+1;i++){
            Arrays.fill(dp[i],-1);
        }
        return memo(n,m,s,rev,dp);
    }
    public int memo(int i, int j, String s, String rev, int[][] dp){
        if(i==0 || j==0){
            dp[i][j]=0;
            return 0;
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        if(s.charAt(i-1)== rev.charAt(j-1)){
            dp[i][j]= 1+ memo(i-1,j-1,s,rev,dp);
            return dp[i][j];
        }
        else{
            int case1= memo(i-1,j,s,rev,dp);
            int case2 = memo(i,j-1,s,rev,dp);
            dp[i][j]= Math.max(case1,case2);
            return dp[i][j];
        }
    }
}