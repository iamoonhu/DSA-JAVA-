class Solution {
    static int maxp;
    public int maxProfit(int[] prices, int fee) {
        int n= prices.length;
        int dp[][] = new int[n][2];
        for(int[] x: dp){
            Arrays.fill(x,-1);
        }

        return recur(dp,prices,fee,0,1,n); 
    }
    public int recur(int[][] dp, int[] prices, int fee, int index, int buy, int n){
        if(index==n) return 0;

        if(dp[index][buy]!=-1) return dp[index][buy];

        if(buy==1){
            maxp=Math.max(-prices[index]+recur(dp,prices,fee,index+1,0,n),recur(dp,prices,fee,index+1,1,n));
        }else{
            maxp=Math.max(-fee+prices[index]+recur(dp,prices,fee,index+1,1,n),recur(dp,prices,fee,index+1,0,n));
        }

        return dp[index][buy]=maxp;
    }
}