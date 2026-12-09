class Solution {
    public int countPrimes(int n) {
        boolean[] isprime = new boolean[n];
        Arrays.fill(isprime,true);
        if(n<0)
        {
            return 0;
        }       
        if(n>0)
        {
            isprime[0]=false;
        }
        if(n>=2)
        {
            isprime[1]=false;
        }
        for(int i=2;i*i<n;i++)
        {
            if(isprime[i])
            {
                for(int j=i*i;j<n;j+=1)
                {
                    isprime[j]=false;

                }
            }
        }
        int c=0;
        for(int i=0;i<n;i++)
        {
            if(isprime[i]==true)
            {
                c++;
            }
        }
        return c;
    }
}