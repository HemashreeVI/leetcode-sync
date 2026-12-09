
class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {

        int n = s.length();
        int m = sub.length();

        boolean[][] map = new boolean[128][128];

        for (char[] arr : mappings) {
            map[arr[0]][arr[1]] = true;
        }

        for (int i = 0; i <= n - m; i++) {

            boolean valid = true;

            for (int j = 0; j < m; j++) {

                char a = sub.charAt(j);
                char b = s.charAt(i + j);

                if (a != b && !map[a][b]) {
                    valid = false;
                    break;
                }
            }

            if (valid) {
                return true;
            }
        }

        return false;
    }
}
