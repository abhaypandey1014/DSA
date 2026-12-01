class Solution {
    public int help(int grid[][],int r,int c1,int c2,int dp[][][]){
        if(r>=grid.length || c1<0 || c1>=grid[0].length || c2<0 || c2>=grid[0].length) return Integer.MIN_VALUE;
        if(r==grid.length-1){
            if(c1==c2) return grid[r][c1];
            else return grid[r][c1]+grid[r][c2];
        }
        if(dp[r][c1][c2]!=-1) return dp[r][c1][c2];
        int min = Integer.MIN_VALUE;
        for(int i = -1;i<=1;i++){
            for(int j = -1;j<=1;j++){
                int cost = 0;
                if(c1==c2) cost += grid[r][c1]+help(grid,r+1,c1+i,c2+j,dp);
                else cost += grid[r][c1]+grid[r][c2]+help(grid,r+1,c1+i,c2+j,dp);
                min = Math.max(cost,min);
            }
        }
        return dp[r][c1][c2] = min;
    }
    public int cherryPickup(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int dp[][][] = new int[n+1][m+1][m+1];
        for(int i = 0;i<=n;i++){
            for(int j = 0;j<=m;j++){
                Arrays.fill(dp[i][j],-1);
            }
        }
        return help(grid,0,0,m-1,dp);
    }
}