
import java.util.*;

class Solution {

    List<List<Integer>> result = new ArrayList<>();
    List<Integer> current = new ArrayList<>();

    public List<List<Integer>> permuteUnique(int[] nums) {

        Arrays.sort(nums);

        boolean[] visited = new boolean[nums.length];

        backtrack(nums, visited);

        return result;
    }

    public void backtrack(int[] nums, boolean[] visited) {

        if (current.size() == nums.length) {
            result.add(new ArrayList<>(current));
            return;
        }

        for (int i = 0; i < nums.length; i++) {

            if (visited[i]) {
                continue;
            }

            if (i > 0 && nums[i] == nums[i-1] && !visited[i-1]) {
                continue;
            }

            current.add(nums[i]);
            visited[i] = true;

            backtrack(nums, visited);

            current.remove(current.size() - 1);
            visited[i] = false;
        }
    }
}
