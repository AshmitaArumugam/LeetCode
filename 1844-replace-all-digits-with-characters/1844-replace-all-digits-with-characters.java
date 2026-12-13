class Solution {
    public String replaceDigits(String s) {
        int n=s.length();
        int i=0;
        StringBuilder sb=new StringBuilder();
        while(i<n)
        {
            char ch=s.charAt(i);
            if(ch >='a' && ch<='z')
            {
                sb.append(ch);
            }
            else if(ch >= '0' && ch <='9')
            {
                int num=ch-'0';
                sb.append((char)(s.charAt(i-1)+num));
            }
            i++;
        }
        return sb.toString();
    }
}