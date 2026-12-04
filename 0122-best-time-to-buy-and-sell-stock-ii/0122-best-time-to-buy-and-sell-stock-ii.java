class Solution {
    static int maxProfit=0;
    public int maxProfit(int[] prices) {
        int n= prices.length;
        int dp[][] = new int[n][2];
        for(int[] x: dp){
            Arrays.fill(x,-1);
        }

        return recur(0,1,dp,prices,n); 
    }

    public int recur(int index, int buy,int[][] dp, int[] prices, int n){
        if(index==n) return 0;

        if(dp[index][buy]!=-1) return dp[index][buy];
        if(buy==1){
            maxProfit=Math.max(-prices[index]+recur(index+1,0,dp,prices,n), recur(index+1,1,dp,prices,n));
        }else{
            maxProfit=Math.max(prices[index]+recur(index+1,1,dp,prices,n),recur(index+1,0,dp,prices,n));
        }

        return dp[index][buy]=maxProfit;
    }
}