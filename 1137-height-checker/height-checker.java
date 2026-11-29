class Solution {
    public int heightChecker(int[] heights) {
        int i,len=heights.length,count=0;
        int arr[] = new int[len];
        for(i=0;i<len;i++)
        {
            arr[i]=heights[i];
        }
        Arrays.sort(arr);
        for(i=0;i<len;i++)
        {
            if(arr[i]==heights[i])
                count++;
        }
        return len-count;
    }
}