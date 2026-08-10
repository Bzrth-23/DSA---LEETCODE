class Solution {
    public boolean winnerSquareGame(int n) {
        int dp[]=new int[n+1];
        for(int i=1;i<n+1;i++){
            for(int k=1;k*k<=i;k++){
                if(dp[i-(k*k)]==0){
                    dp[i]=1;
                    break;
                }
            }
        }
        return dp[n]==1;
    }
}
