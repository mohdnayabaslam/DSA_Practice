class Solution {
    public List<List<Integer>> groupThePeople(int[] groupSizes) {
        int i,len=groupSizes.length;
        HashMap<Integer, List<Integer>> map = new HashMap<>();
        for (i=0;i<len;i++) 
        {
            map.computeIfAbsent(groupSizes[i], k -> new ArrayList<>()).add(i);
        }

        List<List<Integer>> result = new ArrayList<>();
        for (var entry : map.entrySet()) 
        {
            int size = entry.getKey();
            List<Integer> indices = entry.getValue();
            for (int start=0;start<indices.size();start=start+size) 
            {
                result.add(indices.subList(start, start + size));
            }
        }
        return result;
    }
}   