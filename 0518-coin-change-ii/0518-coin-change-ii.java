class Solution {
    public int change(int amount, int[] coins) {
        //Memoization 
        int n= coins.length;
        int[][] dp= new int[n][amount+1];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }
        int ans = recur(amount,coins,n-1,dp);
        return ans;
    }
    public int recur(int amount, int[] coins, int idx, int[][] dp){

        if(amount == 0){
            return 1;
        }

        if(idx==0){
            if(amount%coins[idx]==0){
                dp[idx][amount]= 1;
                return 1;
            }
            dp[idx][amount]=0;
            return 0;
        }
        if(dp[idx][amount] != -1){
            return dp[idx][amount];
        }
        int pick=0;
        if(amount>=coins[idx]){
            pick = recur(amount-coins[idx],coins,idx,dp);
        }
        int noPick = recur(amount,coins,idx-1,dp);

        dp[idx][amount]= pick + noPick;
        return dp[idx][amount];
    }
}