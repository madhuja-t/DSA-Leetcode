class Solution {
    int[] dp;
    public int combinationSum4(int[] nums, int target) {
        dp = new int[target+1];
       // Arrays.fill(dp, -1);
        dp[0] = 1;
        for(int sum = 1; sum<= target; sum++){
            for(int num : nums){
                if(sum- num>=0){
                    dp[sum] += dp[sum-num];
                }
            }
        }
        return dp[target];
    }
}