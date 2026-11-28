class Solution 
{
    public int countGoodNumbers(long n) 
    {
        long even=(n+2-1)/2;
        long odd=n/2;
        long mod=(long)1e9+7;
        return (int)((pow(5,even,1,mod) * pow(4,odd,1,mod)%mod));
    }
    public long pow(long base,long exp,long ans,long mod)
    {
        if(exp==0)
        {
            return ans;
        }
        if(exp%2==1)
        {
            ans=(ans*base)%mod;
        }
        base=(base*base)%mod;
        return pow(base,exp/2,ans,mod);
    }
}