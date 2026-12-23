
class Solution {
    public long appealSum(String s) {

        int n = s.length();

        int[] last = new int[26];

        for (int i = 0; i < 26; i++) {
            last[i] = -1;
        }

        long ans = 0;
        long sum = 0;

        for (int i = 0; i < n; i++) {

            int ch = s.charAt(i) - 'a';

            sum = sum + i - last[ch];

            ans = ans + sum;

            last[ch] = i;
        }

        return ans;
    }
}
