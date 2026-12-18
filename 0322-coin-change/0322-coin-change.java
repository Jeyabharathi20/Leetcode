class Solution {
    public int coinChange(int[] coins, int amount) {
        int n=coins.length;
       
        int[] dp=new int[amount+1];
        Arrays.fill(dp,(int)1e9);
        dp[0]=0;
        for(int i=1;i<=amount;i++){
            for(int j=0;j<n;j++){
                if(coins[j]<=i){
                    dp[i]=Math.min(dp[i],dp[i-coins[j]]+1);
                }
            }
        }
        return dp[amount]<(int)1e9 ? dp[amount] : -1;
    }
}