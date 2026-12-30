class Solution {
    public String kthDistinct(String[] a, int k) {
        java.util.Map<String, Integer> m = new java.util.LinkedHashMap<>();
        for (String s : a) {
            m.put(s, m.getOrDefault(s, 0) + 1);
        }
        int c = 0;
        for (java.util.Map.Entry<String, Integer> e : m.entrySet()) {
            if (e.getValue() == 1) {
                c++;
                if (c == k) {
                    return e.getKey();
                }
            }
        }
        return "";
    }
}                                                                                 