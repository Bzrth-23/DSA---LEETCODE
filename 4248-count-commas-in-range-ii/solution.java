class Solution {
    public long countCommas(long n) {
        long a=(String.valueOf(n).length()-1)/3;
        return a*(n+1)-((long)Math.pow(1000,a+1)-1000)/999;
    }
}
