class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals,(a,b)->Integer.compare(a[0],b[0]));
        int ans[][]=new int[intervals.length][2];
        ans[0][0]=intervals[0][0];
        ans[0][1]=intervals[0][1];
        int inx=0;
        for(int i=1;i<intervals.length;i++){
            if(intervals[i][0]<=ans[inx][1]) ans[inx][1]=Math.max(intervals[i][1],ans[inx][1]);
            else {
                inx++;
                    ans[inx][0]=intervals[i][0];
                    ans[inx][1]=intervals[i][1];
            }
        }
        int arr[][]=Arrays.copyOf(ans,inx+1);
        return arr;
    }
}
