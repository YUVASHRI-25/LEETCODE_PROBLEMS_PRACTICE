
class Solution {
    public String capitalizeTitle(String title) {
        String[] words = title.split(" ");
        String ans = "";

        for (int i = 0; i < words.length; i++) {
            String word = words[i].toLowerCase();

            if (word.length() <= 2) {
                ans = ans + word;
            } else {
                ans = ans + Character.toUpperCase(word.charAt(0))
                      + word.substring(1);
            }

            if (i < words.length - 1) {
                ans = ans + " ";
            }
        }

        return ans;
    }
}
