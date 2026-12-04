class Solution {
    public int firstMatchingIndex(String s) {
        int i,len=s.length();
        char ch1,ch2;
        for(i=0;i<len;i++)
        {
            ch1=s.charAt(i);
            ch2=s.charAt(len-i-1);
            if(ch1==ch2)
                return i;
        }
        return -1;
    }
}