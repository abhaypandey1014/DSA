class Solution {
    public int help(String s,int i,int n,int dp[]){
        if(i==n) return 0;
        if(dp[i]!=-1) return dp[i];
        int min = Integer.MAX_VALUE;
        StringBuilder sb = new StringBuilder();
        int cost = 0;
        for(int j = i;j<n;j++){
            if(isPalin(i,j,s)){
                cost = 1+help(s,j+1,n,dp);
                min = Math.min(min,cost);
            }
        }
        return dp[i] = min;
    }
    public boolean isPalin(int i,int j,String s){
        // int i = 0;
        // int j = s.length()-1;
        while(i<j){
            if(s.charAt(i)!=s.charAt(j)) return false;
            else {
                i++;
                j--;
            }
        }
        return true;
    }
    public int minCut(String s) {
        int n = s.length();
        int dp[] = new int[n+1];
        Arrays.fill(dp,-1);
        return help(s,0,n,dp)-1;
    }
}