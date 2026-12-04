class Solution {
    public int minFallingPathSum(int[][] matrix) {
        int m=matrix.length;
        int n=matrix[0].length;
        int dp[][]= new int[m][n];
        for(int i=0;i<m;i++){
            Arrays.fill(dp[i],100000);
        }
        for(int i=0;i<n;i++){
            dp[m-1][i]=matrix[m-1][i];   //initializing the base values of the grid
        }

        //starting from the 2nd last column 
        for(int i=m-2;i>=0;i--){
            for(int j=0;j<n;j++){
                int leftd=100000000;
                int rightd=10000000;

                if(j-1>=0) leftd=Math.min(leftd,dp[i+1][j-1]);
                if(j+1<n) rightd=dp[i+1][j+1];
                dp[i][j]=matrix[i][j]+Math.min(dp[i+1][j],Math.min(leftd,rightd));
            }
        }

        int ans=dp[0][0];
        for(int i=1;i<n;i++){
            ans=Math.min(ans,dp[0][i]);
        }

        return ans;
    }

    static int recur(int dp[][], int matrix[][], int row,int col, int m, int n){
        //base case 1
        if(row>=m || col<0 || col>=n) return 100000;

        // we are at destination
        if(row==m-1){
           return matrix[row][col];   
        }

        //base case 3
        if(dp[row][col]!=100000){
           return dp[row][col];
        }

        int down=recur(dp,matrix,row+1,col, m, n);
        int leftdown=recur(dp,matrix,row+1,col-1, m, n);
        int rightdown=recur(dp,matrix,row+1,col+1, m, n);

        int min=Math.min(down,Math.min(leftdown,rightdown));

        return dp[row][col]=min+matrix[row][col];
    }

}