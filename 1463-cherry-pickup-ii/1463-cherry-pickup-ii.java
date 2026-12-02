class Solution {
    public int cherryPickup(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        int[][][] dp= new int[m][n][n];
        for(int[][] x: dp){
            for(int[] y: x){
                Arrays.fill(y,-1);
            }
        }

        return recur(dp,grid,0,0,n-1,m,n);
    }
    static int recur(int[][][] dp, int[][] grid, int i,int j1, int j2, int m, int n){
        //base case 1- out of boundary
        if(j1<0|| j1>=n|| j2<0 || j2>=n){
            return -100000000;
        }

        //base case 2 --> destination
        if(i==m-1){
            if(j1==j2){ // both jump on the same cell
                return grid[i][j1];
            }else{
                return (grid[i][j1]+grid[i][j2]);
            }
        }

        if(dp[i][j1][j2]!=-1) return dp[i][j1][j2];
        int maxi=-100000000;
        for(int x=-1;x<=1;x++){
            for(int y=-1;y<=1;y++){
                if(j1==j2){
                    maxi=Math.max(maxi,grid[i][j1]+recur(dp,grid,i+1,j1+x,j2+y,m,n));
                    
                }else{
                    maxi=Math.max(maxi,grid[i][j1]+grid[i][j2]+recur(dp,grid,i+1,j1+x,j2+y,m,n));
                    
                }
            }
        }

        return dp[i][j1][j2]=maxi;
    }
}