class Solution {
    public int lengthOfLongestSubstring(String s) {
        if(s.length()==0) return 0;
        int max=1;
        int l=0;
        HashMap<Character,Integer>map=new HashMap<>();
        for(int i=0;i<s.length();i++){
            if(map.containsKey(s.charAt(i))){
                l=Math.max(l,map.get(s.charAt(i))+1);
            }
            max=Math.max(max,i-l+1);
            map.put(s.charAt(i),i);
        }
        return max;
    }
}
