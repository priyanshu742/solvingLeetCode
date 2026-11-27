class Solution 
{
    public double myPow(double x, int n) 
    {
        long m=n;
        int negative=0;
        if(m<0)
        {
            m=-m;
            negative=1;
        }
        double ans=1;
        double result=calculate(x,m,ans);
        if(negative==1)
        {
            result=1/result;
        }
        return result;
    }
    public double calculate(double x, long n,double ans)
    {
        if(n==0)
        {
            return ans;
        }
        if(n%2==0)
        {
            x=x*x;
            return calculate(x,n/2,ans);
        }
        else if(n%2==1)
        {
            ans=ans*x;
            return calculate(x,n-1,ans);
        }
        return 0.0;
    }    
}