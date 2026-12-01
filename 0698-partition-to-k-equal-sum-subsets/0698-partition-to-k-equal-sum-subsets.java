class Solution {
    public boolean help(int nums[],int sum,int bits,int tar,int maxBit,Boolean dp[]){
        if(bits==maxBit) return true;
        if(dp[bits]!=null) return dp[bits];
        if(sum==tar) return dp[bits] = help(nums,0,bits,tar,maxBit,dp);
        for(int i = 0;i<nums.length;i++){
            if((bits & (1<<i))!=0) continue;
            if(sum+nums[i]>tar) break;
            if(help(nums,sum+nums[i],bits|(1<<i),tar,maxBit,dp)) return dp[bits] = true;
        }
        return dp[bits] = false;
    }
    public boolean canPartitionKSubsets(int[] nums, int k) {
        int sum = 0;
        int n = nums.length;
        for(int i = 0;i<n;i++) sum += nums[i];
        int tar = sum/k;
        if(sum%k!=0) return false;
        int maxBit = (1<<n)-1;
        Boolean dp[] = new Boolean[maxBit+1];
        return help(nums,0,0,tar,maxBit,dp);
    }
}