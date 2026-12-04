class Solution {
    public int coinChange(int[] coins, int amount) {
        //Memoization(TOP-DOWN)
        int n= coins.length;
        int[][] dp= new int[n][amount+1];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }
        int ans = recur(amount,coins,n-1,dp);
        if(ans==(int)1e9){
            return -1;
        }
        return ans;
    }
    public int recur(int amount, int[] coins, int idx, int[][] dp){
        
        if(amount == 0) {
        return 0;
        }

        if(idx==0){
            if(amount%coins[idx]==0){
                dp[idx][amount]= amount/coins[idx];
                return amount/coins[idx];
            }
            dp[idx][amount]= (int)1e9;
            return (int)1e9;
        }
        if(dp[idx][amount] != -1){
            return dp[idx][amount];
        }
        int pick=(int)1e9;
        if(amount>=coins[idx]){
            pick = 1 + recur(amount-coins[idx],coins,idx,dp);
        }
        int noPick = 0 + recur(amount,coins,idx-1,dp);

        dp[idx][amount]= Math.min(pick,noPick);
        return dp[idx][amount];
    }
}