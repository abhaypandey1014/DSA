class Solution {
    public int help(int[] days, int[] costs,int i,int curr,int dp[][]){
        if(i>=days.length) return 0;
        // if(curr>=days[days.length-1]) return 466;
        //pick ---> 1
        if(dp[i][curr]!=-1) return dp[i][curr];
        if(curr>=days[i]) return dp[i][curr] = help(days,costs,i+1,curr,dp);
        int way1 = costs[0]+help(days,costs,i+1,days[i],dp);
        int way2 = costs[1]+help(days,costs,i+1,days[i]+6,dp);
        int way3 = costs[2]+help(days,costs,i+1,days[i]+29,dp);
        
        return dp[i][curr] = Math.min(way1,Math.min(way2,way3));
    }
    public int mincostTickets(int[] days, int[] costs) {
        int n = days.length;
        int dp[][] = new int[days.length][400];
        for(int i = 0;i<dp.length;i++) Arrays.fill(dp[i],-1);
        return help(days,costs,0,0,dp);
    }
}