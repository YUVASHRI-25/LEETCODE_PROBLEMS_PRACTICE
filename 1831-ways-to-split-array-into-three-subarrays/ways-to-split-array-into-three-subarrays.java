import java.util.*;

class Solution {
    public int waysToSplit(int[] nums) {

        int n = nums.length;
        int mod = 1000000007;

        int[] prefix = new int[n];

        prefix[0] = nums[0];

        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + nums[i];
        }

        long ans = 0;

        for (int i = 0; i < n - 2; i++) {

            int left = prefix[i];

            int low = i + 1;
            int high = n - 2;
            while (low <= high) {
                int mid = low + (high - low) / 2;

                int middle = prefix[mid] - prefix[i];

                if (middle >= left) {
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            }

            int start = low;

            low = start;
            high = n - 2;
            while (low <= high) {
                int mid = low + (high - low) / 2;

                int middle = prefix[mid] - prefix[i];
                int right = prefix[n - 1] - prefix[mid];

                if (middle <= right) {
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }
            }

            int end = high;

            if (end >= start) {
                ans += end - start + 1;
            }
        }

        return (int)(ans % mod);
    }
}