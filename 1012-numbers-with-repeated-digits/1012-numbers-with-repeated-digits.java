class Solution {
    public int numDupDigitsAtMostN(int n) {
        List<Integer> digits = new ArrayList<>();
        for (int x = n + 1; x > 0; x /= 10) digits.add(0, x % 10);
        int len = digits.size(), unique = 0;

        // shorter numbers
        for (int i = 1; i < len; i++) unique += 9 * perm(9, i - 1);

        // same length, strictly less than n+1
        boolean[] seen = new boolean[10];
        for (int i = 0; i < len; i++) {
            int cur = digits.get(i);
            for (int d = (i == 0 ? 1 : 0); d < cur; d++)
                if (!seen[d]) unique += perm(9 - i, len - i - 1);
            if (seen[cur]) break;
            seen[cur] = true;
        }
        return n - unique;
    }

    private int perm(int m, int k) {
        int r = 1;
        for (int i = 0; i < k; i++) r *= m - i;
        return r;
    }
}