class Solution {
    public String removeDuplicates(String s) {
    char stack[]=new char[s.length()];
    int top=-1;
    for(int i=0;i<s.length();i++)
    {
        char c=s.charAt(i);
        if(top==-1)
        {
            top++;
            stack[top]=c;
        }
        else
        {
            if(stack[top]==c)
            {
                top--;
            }
            else
            {
                top++;
                stack[top]=c;
            }
    
        }
    }
    StringBuilder sb=new StringBuilder();
        for(int i=0;i<=top;i++)
        {
            sb.append(stack[i]);
        }
        return sb.toString();
    
    }
}