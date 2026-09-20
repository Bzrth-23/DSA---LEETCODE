class Solution {
    public int reverseDegree(String s) {
        int ans=0,inx=1;
        for(char c:s.toCharArray()){
            ans+=(26-(c-'a'))*(inx++);
        }
        return ans;
    }
}
