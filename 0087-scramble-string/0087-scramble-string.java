
class Solution {
    int[][][] dp;

    public boolean isScramble(String s1, String s2) {
        int n = s1.length();

        dp = new int[n][n][n + 1];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                for (int k = 0; k <= n; k++) {
                    dp[i][j][k] = -1;
                }
            }
        }

        return solve(s1, s2, 0, 0, n);
    }

    public boolean solve(String s1, String s2, int i, int j, int len) {

        if (s1.substring(i, i + len).equals(s2.substring(j, j + len))) {
            return true;
        }

        if (dp[i][j][len] != -1) {
            return dp[i][j][len] == 1;
        }

        int[] freq = new int[26];

        for (int k = 0; k < len; k++) {
            freq[s1.charAt(i + k) - 'a']++;
            freq[s2.charAt(j + k) - 'a']--;
        }

        for (int count : freq) {
            if (count != 0) {
                dp[i][j][len] = 0;
                return false;
            }
        }

        for (int k = 1; k < len; k++) {

            boolean noSwap =
                solve(s1, s2, i, j, k) &&
                solve(s1, s2, i + k, j + k, len - k);

            if (noSwap) {
                dp[i][j][len] = 1;
                return true;
            }

            boolean swap =
                solve(s1, s2, i, j + len - k, k) &&
                solve(s1, s2, i + k, j, len - k);

            if (swap) {
                dp[i][j][len] = 1;
                return true;
            }
        }

        dp[i][j][len] = 0;
        return false;
    }
}
