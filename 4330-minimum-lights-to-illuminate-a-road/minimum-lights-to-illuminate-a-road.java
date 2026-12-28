class Solution {
    public int minLights(int[] lights) {
        int i,len=lights.length;
        int[] diff = new int[len]; 
        for (i=0;i<len;i++) 
        {
            if (lights[i]>0) 
            {
                int l = Math.max(0,i-lights[i]);
                int r = Math.min(len-1,i+lights[i]);
                diff[l]++;
                if(r+1<len) 
                    diff[r+1]--;
            }
        }
        int sum=0,gap=0,ans=0;
        for (int d : diff) 
        {
            sum=sum+d;
            if (sum==0)
                gap++;
            else 
            {
                ans=ans+(gap+2)/3;
                gap=0;
            }
        }
        ans=ans+(gap+2)/3;
        return ans;
    }
}   