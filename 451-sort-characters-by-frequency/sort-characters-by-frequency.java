class Solution {
    public String frequencySort(String s) {
        int i,j,len=s.length();
        char ch;
        HashMap<Character,Integer> map = new HashMap<>();
        for(i=0;i<len;i++)
        {
            ch=s.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        ArrayList<Integer> list = new ArrayList<>(map.values());
        Collections.sort(list);
        StringBuilder sb = new StringBuilder();
        for(j=list.size()-1;j>=0;j--)
        {
            int freq = list.get(j);
            for(Map.Entry<Character,Integer> entry : map.entrySet())
            {
                if(entry.getValue()==freq)
                {
                    char c=entry.getKey();
                    sb.append(String.valueOf(c).repeat(freq));
                    map.remove(c);
                    break;
                }
            }
        }
        return sb.toString();
    }
}