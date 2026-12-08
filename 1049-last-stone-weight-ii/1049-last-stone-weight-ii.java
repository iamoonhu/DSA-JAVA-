class Solution {
    public int lastStoneWeightII(int[] stones) {
        int sum=0;
        for(int s: stones){
            sum+=s;
        }
        int target=sum/2;
        boolean[] dp= new boolean[target+1];
        dp[0]=true;
        int maxSum=0;
        for(int stone: stones){
            for(int j=target; j>=stone; j--){
                if(dp[j-stone]){
                    dp[j]=true;
                    maxSum=Math.max(maxSum,j);
                }
            }
        }

        return sum-2*maxSum;
    }
}