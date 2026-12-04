class Solution {
    int count = 0;

    public int numSquarefulPerms(int[] nums) {
        Arrays.sort(nums);
        dfs(nums, new boolean[nums.length], -1, 0);
        return count;
    }

    private void dfs(int[] nums, boolean[] used, long prev, int depth) {
        if (depth == nums.length) { count++; return; }
        for (int i = 0; i < nums.length; i++) {
            if (used[i]) continue;
            if (i > 0 && nums[i] == nums[i - 1] && !used[i - 1]) continue;
            if (prev != -1 && !isSquare(prev + nums[i])) continue;
            used[i] = true;
            dfs(nums, used, nums[i], depth + 1);
            used[i] = false;
        }
    }

    private boolean isSquare(long x) {
        long r = (long) Math.sqrt((double) x);
        while (r * r > x) r--;
        while ((r + 1) * (r + 1) <= x) r++;
        return r * r == x;
    }
}