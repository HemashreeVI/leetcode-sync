class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int[] cnt = new int[n + 1];
        for (int[] it : items) cnt[it[0]]++;

        long[] mult = new long[n + 1];
        for (int f = 1; f <= n; f++)
            if (cnt[f] > 0)
                for (int m = f; m <= n; m += f) mult[f] += cnt[m];

        long pmin = Long.MAX_VALUE;
        for (int[] it : items) pmin = Math.min(pmin, it[1]);

        long[][] units = new long[n][];
        int sz = 0;
        for (int[] it : items)
            if (mult[it[0]] > 1) units[sz++] = new long[]{it[1], mult[it[0]] - 1};
        long[][] u = java.util.Arrays.copyOf(units, sz);
        java.util.Arrays.sort(u, (a, b) -> Long.compare(a[0], b[0]));

        long rem = budget, total = 0;
        for (long[] x : u) {
            long p = x[0], d = x[1];
            if (p >= 2 * pmin || p > rem) break;
            long k = Math.min(d, rem / p);
            total += 2 * k;
            rem -= k * p;
            if (k < d) break;
        }
        return (int) (total + rem / pmin);
    }
}