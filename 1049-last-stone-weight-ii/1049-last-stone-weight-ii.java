class Solution {
    int[][] dp;
    public int lastStoneWeightII(int[] stones) {
        int n = stones.length;
        int t=0;
        for(int ele : stones){
            t+=ele;
        }
        int target = t/2;
        dp = new int[n+1][target+1];
        for(int i=0;i<=n;i++){
            dp[i][0] = 1;//sum zero is always possible empty subset;
        }
        for(int j=1;j<=t/2;j++){
            dp[0][j] = 0;//with zero elements sum j is impossible;
        }
        for(int i=1;i<=n;i++){
            for(int j=0;j<=target;j++){
                if(stones[i-1]<=j){
                    int inc = dp[i-1][j-stones[i-1]];
                    int ex = dp[i-1][j];
                    dp[i][j] = Math.max(inc,ex);
                }else{
                    dp[i][j] = dp[i-1][j];
                }
            }
        }
       /* int min = Integer.MAX_VALUE;
        for(int j=0;j<=t/2;j++){
            if(dp[n][j] ==1){
                min = Math.min(min, Math.abs(t-2*j));
            }
        }
        return min;*/
        for(int j= target;j>=0;j--){
            if(dp[n][j] ==1){
                return Math.abs(t-2*j);
            }
        }
        return 0;
    }
}