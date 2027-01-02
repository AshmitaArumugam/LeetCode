class Solution {
    public int secondHighest(String s) {
        int num[]=new int[10];
        int slar=-1;
        for(int i=0;i<s.length();i++)
        {
            if(s.charAt(i)>='0' &&s.charAt(i)<='9')
            {
                num[s.charAt(i)-'0']++;
            }
        }
        int c=0;
        for(int j=9;j>=0;j--)
        {
            if(num[j]!=0)
            {
                c++;
            }
            if(c==2)
            {
                return j;
            }   
        }
        return -1;
    }
}