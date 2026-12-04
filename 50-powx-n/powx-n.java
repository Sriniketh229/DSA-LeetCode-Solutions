class Solution {
    public double myPow(double x, int n) {
        long pow = n;
        if(pow<0){
            pow = -pow;
        }
        double ans=1;
        while(pow>0){
            if((pow&1)==1)
            ans=ans*x;
            x=x*x;
            pow = pow>>1;
        }
        if(n<0)
        ans=1/ans;
        return ans;
    }
}