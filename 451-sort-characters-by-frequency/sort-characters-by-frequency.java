class Solution {
    public String frequencySort(String s) {
        int[] freq = new int[128];

        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i)]++;
        }

        StringBuilder sb = new StringBuilder();

        for (int i = s.length(); i >= 1; i--) {
            for (int j = 0; j < 128; j++) {
                if (freq[j] == i) {
                    for (int k = 0; k < i; k++) {
                        sb.append((char)j);
                    }
                }
            }
        }

        return sb.toString();
    }
}