class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int i,j,len=nums.length;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(i=0;i<len;i++)
        {
            int n=nums[i];
            map.put(n,map.getOrDefault(n,0)+1);
        }
        ArrayList<Integer> list = new ArrayList<>(map.values());
        Collections.sort(list);
        int arr[] = new int[k];
        int count=0;
        for(j=list.size()-1;count<k;j--)
        {
            int value=list.get(j);
            for(Map.Entry<Integer,Integer> entry : map.entrySet())
            {
                if(entry.getValue()==value)
                {
                    arr[count]=entry.getKey();
                    count++;
                    map.remove(entry.getKey());
                    break;
                }
            }
        }
        return arr;
    }
}