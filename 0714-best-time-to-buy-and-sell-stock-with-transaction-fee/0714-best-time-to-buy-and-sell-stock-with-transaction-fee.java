class Solution {
    public int help(int[] prices, int fee,int i,int n,int buy,int dp[][]){
        if(i>=n) return 0;
        //khareede ni hai
        if(dp[i][buy]!=-1) return dp[i][buy];
        int pick = 0;
        int skip = 0;
        if(buy==0) pick = Math.max(-prices[i]+help(prices,fee,i+1,n,1,dp),help(prices,fee,i+1,n,0,dp));
        else skip = Math.max(prices[i]-fee+help(prices,fee,i+1,n,0,dp),help(prices,fee,i+1,n,1,dp));
        return dp[i][buy] = Math.max(pick,skip);
    }
    public int maxProfit(int[] prices, int fee) {
        int n = prices.length;
        int dp[][] = new int[n+1][2];
        for(int i = 0;i<=n;i++) Arrays.fill(dp[i],-1);
        return help(prices,fee,0,n,0,dp);
    }
}