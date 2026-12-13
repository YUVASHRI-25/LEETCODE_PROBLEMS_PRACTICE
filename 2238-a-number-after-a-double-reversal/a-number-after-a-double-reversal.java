class Solution {
    public boolean isSameAfterReversals(int num) {
        int temp=num;
        int rev=0;
        while(temp>0)
        {
            int digit=temp%10;
            rev=rev*10+digit;
            temp=temp/10;
        }
        int temp2=rev;
        int rev1=0;
        while(temp2>0)
        {
            int digit=temp2%10;
            rev1=rev1*10+digit;
            temp2=temp2/10;
        }
        if(num==rev1)
        {
            return true;
        }
        else
        {
            return false;
        }
    }
}