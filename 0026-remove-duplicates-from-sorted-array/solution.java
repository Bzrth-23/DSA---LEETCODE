class Solution {
    public int removeDuplicates(int[] nums) {
        //ArrayList<Integer> arr=new ArrayList<>(nums);
        for(int i=1;i<nums.length;i++){
            if(nums[i]==nums[i-1]) nums[i-1]=Integer.MAX_VALUE;
        }
        int j=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]!=Integer.MAX_VALUE){
                int temp=nums[i];
                nums[i]=nums[j];
                nums[j]=temp;
                j++;
            }
        }
        return j;

    }
}
