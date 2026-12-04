
class Solution {
    public String[] uncommonFromSentences(String s1, String s2) {

        String[] a = s1.split(" ");
        String[] b = s2.split(" ");

        String[] c = new String[a.length + b.length];

        int k = 0;

        for (int i = 0; i < a.length; i++) {
            c[k] = a[i];
            k++;
        }

        for (int i = 0; i < b.length; i++) {
            c[k] = b[i];
            k++;
        }

        String[] ans = new String[c.length];

        int index = 0;

        for (int i = 0; i < c.length; i++) {

            int count = 0;

            for (int j = 0; j < c.length; j++) {

                if (c[i].equals(c[j])) {
                    count++;
                }
            }

            if (count == 1) {
                ans[index] = c[i];
                index++;
            }
        }

        String[] result = new String[index];

        for (int i = 0; i < index; i++) {
            result[i] = ans[i];
        }

        return result;
    }
}


