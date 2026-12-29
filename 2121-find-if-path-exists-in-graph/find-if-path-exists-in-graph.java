class Solution {
    int[] p;

    public boolean validPath(int n, int[][] e, int s, int d) {
        p = new int[n];

        for (int i = 0; i < n; i++) {
            p[i] = i;
        }

        for (int[] x : e) {
            int a = f(x[0]);
            int b = f(x[1]);

            if (a != b) {
                p[a] = b;
            }
        }

        return f(s) == f(d);
    }

    int f(int x) {
        return p[x] == x ? x : (p[x] = f(p[x]));
    }
}