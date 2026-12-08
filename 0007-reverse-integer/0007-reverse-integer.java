class Solution {
    public int reverse(int x) {
        int sum=0;
        int rem=0;
        int c=0;
        if(x<0)
        {
            x=-(x);
            c++;
        }
        while(x>0)
        {   
            if (sum > Integer.MAX_VALUE / 10 ||
               (sum == Integer.MAX_VALUE / 10 && rem > 7)) {
                return 0;
            }
            if (sum < Integer.MIN_VALUE / 10 ||
               (sum == Integer.MIN_VALUE / 10 && rem < -8)) {
                return 0;
            }
            rem=x%10;
            sum=sum*10+rem;
            x=x/10;
        }
        if(c==1)
            return -sum;
        return sum;
    }
}