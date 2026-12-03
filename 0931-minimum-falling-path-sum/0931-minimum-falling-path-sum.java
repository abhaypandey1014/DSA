class Solution {
    public int help(int dp[][],int i ,int j,int matrix[][],int n ,int m){
        if(j<0 || j>=m ) return Integer.MAX_VALUE;
        if(i==n-1) return matrix[i][j];
        if(dp[i][j]!=Integer.MAX_VALUE) return dp[i][j];
        int way1 =help(dp,i+1,j+1,matrix,n,m);
        int way2 =help(dp,i+1,j-1,matrix,n,m);
        int way3 =help(dp,i+1,j,matrix,n,m); 
        return dp[i][j] = matrix[i][j]+Math.min(way1,Math.min(way2,way3));
    }
    public int minFallingPathSum(int[][] matrix) {
        int n = matrix.length;
        int m = matrix[0].length;
        int min = 10000;
        int dp[][] = new int[n][m];
        for(int i = 0;i<=dp.length-1;i++) Arrays.fill(dp[i],Integer.MAX_VALUE);
        for(int i = 0;i<m;i++) min = Math.min(min,help(dp,0,i,matrix,n,m));
        return min;
    }
}