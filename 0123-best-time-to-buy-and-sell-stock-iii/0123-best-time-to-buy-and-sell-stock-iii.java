class Solution {
    static int maxP;
    public int maxProfit(int[] prices) {
        int n= prices.length;
        int[][][] dp= new int[n][2][3];
        for(int[][] x: dp){
            for(int[] y: x){
                Arrays.fill(y,-1);
            }
        }

        return recur(dp,prices,0,1,n,0);
    }
    public int recur(int[][][] dp, int[] prices, int index, int buy, int n, int count){
        //base case 1 
        if(index==n) return 0;

        //base case 2
        if(count==2) return 0;

        if(dp[index][buy][count]!=-1) return dp[index][buy][count];

        if(buy==1){
            maxP=Math.max(-prices[index]+recur(dp,prices,index+1,0,n,count),recur(dp,prices,index+1,1,n,count));
        }else{
            maxP=Math.max(prices[index]+recur(dp,prices,index+1,1,n,count+1),recur(dp,prices,index+1,0,n,count));
        }

        return dp[index][buy][count]= maxP;
    }
}