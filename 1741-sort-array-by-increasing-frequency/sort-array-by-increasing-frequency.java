import java.util.*;

class Solution {
    public int[] frequencySort(int[] nums) {

        int[] freq = new int[nums.length];

        for (int i = 0; i < nums.length; i++) {
            int count = 0;

            for (int j = 0; j < nums.length; j++) {
                if (nums[i] == nums[j]) {
                    count++;
                }
            }

            freq[i] = count;
        }

        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {

                if (freq[i] > freq[j] ||
                   (freq[i] == freq[j] && nums[i] < nums[j])) {

                    int temp = nums[i];
                    nums[i] = nums[j];
                    nums[j] = temp;

                    int t = freq[i];
                    freq[i] = freq[j];
                    freq[j] = t;
                }
            }
        }

        return nums;
    }
}