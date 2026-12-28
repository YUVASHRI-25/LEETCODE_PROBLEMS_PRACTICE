class Solution {
    public long minimumOperations(int[] nums, int[] target) {
        long ans = 0;
        long prev = 0;

        for (int i = 0; i < nums.length; i++) {
            long diff = (long) target[i] - nums[i];

            if (diff > 0) {
                if (prev > 0) {
                    ans += Math.max(0, diff - prev);
                } else {
                    ans += diff;
                }
            } 
            else if (diff < 0) {
                if (prev < 0) {
                    ans += Math.max(0, prev - diff);
                } else {
                    ans += -diff;
                }
            }

            prev = diff;
        }

        return ans;
    }
}