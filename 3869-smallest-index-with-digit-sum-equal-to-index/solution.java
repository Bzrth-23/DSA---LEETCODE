class Solution {
    public int smallestIndex(int[] nums) {
        for(int i=0;i<nums.length;i++){
            int val=nums[i];
            int d=0;
            while(val>0){
                d+=val%10;
                val/=10;
            }
            if(d==i) return i;
            
        }

        return -1;
    }
}
