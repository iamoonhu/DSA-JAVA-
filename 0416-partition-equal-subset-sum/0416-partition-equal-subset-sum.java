class Solution {
    public boolean canPartition(int[] nums) {
        int n=nums.length;
        int sum=0;
        for(int x:nums){
            sum+=x;
        }

        if(sum%2!=0) return false;  // odd total sum
        int target=sum/2;
        int dp[][]= new int[n][target+1];

        for(int[] x: dp){
            Arrays.fill(x,-1);
        }

        return sol(nums,0,n,target,dp);
    }
    public boolean sol(int[] nums, int index, int n,int target, int[][] dp){
        if(target==0){
           return true;
        }

        if(index>=n || target<0) return false;

        if(dp[index][target]!=-1) return dp[index][target]==1;

        //take
        boolean take=sol(nums,index+1,n,target-nums[index],dp);

        //not take
        boolean notake=sol(nums,index+1,n,target,dp);

        dp[index][target]=(take||notake) ? 1:0;

        return dp[index][target]==1;
    }
}