class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int s=0;
        int c=0;
        for(int i=0;i<k;i++)
        {
            s+=arr[i];
        }
        if(s>=k*threshold)
        {
            c++;
        }
        for(int i=k;i<arr.length;i++)
        {
            s=s-arr[i-k];
            s=s+arr[i];
            if(s>=k*threshold)
            {
                c++;
            }
        }
        return c;
    }
}