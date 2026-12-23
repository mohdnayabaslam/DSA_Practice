class Solution {
    public int[] occurrencesOfElement(int[] nums, int[] queries, int x) 
    {
        List<Integer> al = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) 
        {
            if (nums[i] == x)
                al.add(i);
        }
        int[] ans = new int[queries.length];
        for (int i = 0; i < queries.length; i++) 
        {
            int idx = queries[i] - 1;
            ans[i] = (idx < al.size()) ? al.get(idx) : -1;
        }
        return ans;
    }
}   