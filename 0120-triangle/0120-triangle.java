class Solution {
    public int help(int i,int j,List<List<Integer>> triangle,int[][] dp)
    {
        if(i==triangle.size()-1 ) return triangle.get(i).get(j);
        if(dp[i][j]!=Integer.MAX_VALUE) return dp[i][j];
        int add = triangle.get(i).get(j)+help(i+1,j,triangle,dp);
        int sub = triangle.get(i).get(j)+help(i+1,j+1,triangle,dp);
        return dp[i][j] = Math.min(add,sub);
    }
    public int minimumTotal(List<List<Integer>> list) {
        int n = list.size();
        int dp[][] = new int[n][n];
        for(int i = 0;i<n;i++)
        {
            Arrays.fill(dp[i],Integer.MAX_VALUE);
        }
        return help(0,0,list,dp);
    }
}