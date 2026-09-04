class Solution {
    public int firstStableIndex(int[] nums, int k) {
        int n=nums.length;
        int arr[]=new int[n];
        int m=Integer.MAX_VALUE;
        for(int i=n-1;i>=0;i--){
            m=Math.min(m,nums[i]);
            arr[i]=m;
        }
        int max=0;
        for(int i=0;i<n;i++){
            max=Math.max(max,nums[i]);
            int sc=max-arr[i];
            if(sc<=k) return i;
        }
        return -1;
    }
}
