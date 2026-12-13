
class Solution {
    public int passThePillow(int n, int time) {
        int pos = 1;
        int direction = 1;

        for (int i = 0; i < time; i++) {
            pos = pos + direction;

            if (pos == n) {
                direction = -1;
            }
            else if (pos == 1) {
                direction = 1;
            }
        }

        return pos;
    }
}
