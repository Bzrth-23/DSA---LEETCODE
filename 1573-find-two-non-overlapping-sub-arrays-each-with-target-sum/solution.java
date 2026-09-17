class Solution {
    public int minSumOfLengths(int[] arr, int target) {
        int n=arr.length;
        int in=n+1;
        int[] dp=new int[n];
        for(int i=0;i<n;i++){
            dp[i]=in;
        }
        int l=0;
        int sum=0;
        int ans=in;
        for(int r=0;r<n;r++){
            sum+=arr[r];
            while(sum>target){
                sum-=arr[l];
                l++;
            }
            if(sum==target){
                int len=r-l+1;
                if(l>0 && dp[l-1]!=in){
                    ans=Math.min(ans,len+dp[l-1]);
                }
                dp[r]=len;
            }
            if(r>0){
                dp[r]=Math.min(dp[r],dp[r-1]);
            }
        }
        return ans==in?-1:ans
;    }
}
