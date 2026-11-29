class Solution 
{
    public int minSubArrayLen(int target, int[] nums) 
    {
        int start=0;
        int sum=0;
        int min=Integer.MAX_VALUE;
        for(int end=0;end<nums.length;end++)
        {
            sum=sum+nums[end];
            while(sum>=target)
            {
                int length=end-start+1;
                if(length<min)
                {
                    min=length;
                }
                sum=sum-nums[start];
                start++;
            }
        }
        if(min==Integer.MAX_VALUE)
        {
            return 0;
        }
        return min;
    }
}