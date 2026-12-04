class Solution {
    static int maxP;
    public int maxProfit(int k, int[] prices) {
        int n= prices.length;
        int[][][] dp= new int[n][2][k];
        for(int[][] x: dp){
            for(int[] y: x){
                Arrays.fill(y,-1);
            }
        }

        return recur(dp,prices,0,1,n,0,k);
    }

    public int recur(int[][][] dp, int[] prices, int index, int buy, int n, int count, int k){
        //base case 1 
        if(index==n) return 0;

        //base case 2
        if(count==k) return 0;

        if(dp[index][buy][count]!=-1) return dp[index][buy][count];

        if(buy==1){
            maxP=Math.max(-prices[index]+recur(dp,prices,index+1,0,n,count,k),recur(dp,prices,index+1,1,n,count,k));
        }else{
            maxP=Math.max(prices[index]+recur(dp,prices,index+1,1,n,count+1,k),recur(dp,prices,index+1,0,n,count,k));
        }

        return dp[index][buy][count]= maxP;
    }
}