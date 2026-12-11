
class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        int m = s.length();
        int n = t.length();

        if (m > n) {
            return false;
        }

        int[] left = new int[m + 1];
        int[] right = new int[m + 1];

        int j = 0;

        // Find earliest matching positions
        for (int i = 0; i < m; i++) {

            while (j < n && s.charAt(i) != t.charAt(j)) {
                j++;
            }

            if (j < n) {
                j++;
                left[i + 1] = j;
            }
            else {
                left[i + 1] = n + 1;
            }
        }

        // Find latest matching positions
        j = n - 1;
        right[m] = n;

        for (int i = m - 1; i >= 0; i--) {

            while (j >= 0 && s.charAt(i) != t.charAt(j)) {
                j--;
            }

            if (j >= 0) {
                right[i] = j;
                j--;
            }
            else {
                right[i] = -1;
            }
        }

        // Check every possible replacement position
        for (int i = 0; i < m; i++) {

            if (left[i] < right[i + 1]) {
                return true;
            }
        }

        return false;
    }
}
