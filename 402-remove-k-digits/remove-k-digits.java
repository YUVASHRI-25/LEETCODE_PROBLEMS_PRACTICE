
class Solution {
    public String removeKdigits(String num, int k) {

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < num.length(); i++) {

            char ch = num.charAt(i);

            while (k > 0 && sb.length() > 0 &&
                   sb.charAt(sb.length() - 1) > ch) {

                sb.deleteCharAt(sb.length() - 1);
                k--;
            }

            sb.append(ch);
        }

        while (k > 0) {
            sb.deleteCharAt(sb.length() - 1);
            k--;
        }

        int i = 0;

        while (i < sb.length() && sb.charAt(i) == '0') {
            i++;
        }

        String result = sb.substring(i);

        if (result.length() == 0) {
            return "0";
        }

        return result;
    }
}
