class Solution {
    public int minDeletion(String s, int k) {
        int i,len=s.length();
        int[] freq = new int[26];
        for (i=0;i<len;i++) 
        {
            freq[s.charAt(i)-'a']++;
        }
        Arrays.sort(freq);
        int ans=0;
        for (i=0;i<26-k;i++) 
        {
            ans=ans+freq[i];
        }
        return ans;
    }
}   