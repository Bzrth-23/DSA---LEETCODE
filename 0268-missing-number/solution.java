class Solution {
    public int missingNumber(int[] nums) {
        int max=0,sum=0,l=nums[0];
        for(int n:nums){
            max=Math.max(max,n);
            l=Math.min(l,n);
            
            sum+=n;
        }
        int equ=(max*(max+1))/2;
        if(l!=0) return 0;
        if(equ<=sum) return max+1;
        return equ-sum;
    }
}
