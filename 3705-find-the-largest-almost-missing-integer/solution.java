class Solution {
    public int largestInteger(int[] nums, int k) {
        Map<Integer,Integer>map=new HashMap<>();
        for(int i=0;i<nums.length-k+1;i++){
            Set<Integer> set=new HashSet<>();
            for(int j=i;j<i+k;j++) {
                set.add(nums[j]);
            }
            for(int n: set) map.put(n,map.getOrDefault(n,0)+1);
        }
        int val=-1;
        for(Map.Entry<Integer,Integer> e:map.entrySet()){
            if(e.getValue()==1) val=Math.max(val,e.getKey());
        }
        return val;
    }
}
