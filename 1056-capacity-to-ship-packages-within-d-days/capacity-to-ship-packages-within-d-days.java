
class Solution {
    public int shipWithinDays(int[] weights, int days) {

        int left = 0;
        int right = 0;

        for (int i = 0; i < weights.length; i++) {
            left = Math.max(left, weights[i]);
            right += weights[i];
        }

        while (left < right) {
            int mid = left + (right - left) / 2;

            int count = 1;
            int sum = 0;

            for (int i = 0; i < weights.length; i++) {
                if (sum + weights[i] > mid) {
                    count++;
                    sum = 0;
                }

                sum += weights[i];
            }

            if (count <= days) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return left;
    }
}
