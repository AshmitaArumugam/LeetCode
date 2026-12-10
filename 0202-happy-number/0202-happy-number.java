class Solution {
    public boolean isHappy(int n) {
        int sum=0;
        if(n>=0 && n<=9)
        {
            if(n==1 || n==7)
            {
                return true;
            }
            return false;
        }
        while(n!=1)
        {
        if(n>=0 && n<=9 && n!=1 && n!=7)
        {
            break;
        }    
        int r=0;
        sum=0;
        while(n!=0)
        {
            r=n%10;
            sum=sum+(r*r);
            n=n/10;           
        }
        n=sum;
        }
       if(n==1)
       {
        return true;
       }
       else
        {
         return false;
        }
    }
}