class Solution {
    public boolean checkDivisibility(int n) {
        int t=n;
        int p=1;
        int a=0;
        while(t>0){
            a+=t%10;
            p*=t%10;
            t/=10;
        }
        a+=p;
        return n%a==0
        ;
    }
}
