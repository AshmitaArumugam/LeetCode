class Solution {
    public int firstMatchingIndex(String s) {
        int n=s.length();
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            if(ch==s.charAt(n-i-1))
            {
                return i;
            }
        }
        return -1;
    }
}