class Solution {
    public int findMirrorException(int[] nums) {

        for (int i = 0; i < nums.length; i++) {

            int temp = nums[i];
            long reverse = 0;
            while (temp > 0) {
                int digit = temp % 10;
                reverse = reverse * 10 + digit;
                temp = temp / 10;
            }
            int found = 0;

            for (int j = 0; j < nums.length; j++) {
                if (nums[j] == reverse) {
                    found = 1;
                    break;
                }
            }
            if (found == 0) {
                return nums[i];
            }
        }

        return -1;
    }
}