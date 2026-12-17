class Solution {
    public String replaceDigits(String s) {
        int i,len=s.length();
        char ch;
        StringBuilder sb = new StringBuilder();
        for(i=0;i<len;i++)
        {
            ch=s.charAt(i);
            if(!Character.isDigit(ch))
            {
                sb.append(ch);
            }
            else
            {
                char newch=(char) (s.charAt(i-1)+(ch-'0'));
                sb.append(newch);
            }
        }
        return sb.toString();
    }
}