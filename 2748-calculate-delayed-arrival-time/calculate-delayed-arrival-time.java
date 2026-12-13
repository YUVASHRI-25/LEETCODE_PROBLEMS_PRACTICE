class Solution {
    public int findDelayedArrivalTime(int arrivalTime, int delayedTime) {
        int ans=0;
        ans=(arrivalTime+delayedTime)%24;
        return ans;
    }
}