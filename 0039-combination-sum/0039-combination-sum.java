
import java.util.*;

class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {

        List<List<Integer>> ans = new ArrayList<>();

        findCombinations(0, candidates, target, new ArrayList<>(), ans);

        return ans;
    }

    public void findCombinations(int index, int[] arr, int target,
                                 List<Integer> current,
                                 List<List<Integer>> ans) {

        // Base case
        if (index == arr.length) {
            if (target == 0) {
                ans.add(new ArrayList<>(current));
            }
            return;
        }

        // Pick the current element
        if (arr[index] <= target) {
            current.add(arr[index]);

            // Same index because repetition is allowed
            findCombinations(index, arr, target - arr[index], current, ans);

            // Backtracking
            current.remove(current.size() - 1);
        }

        // Not pick the current element
        findCombinations(index + 1, arr, target, current, ans);
    }
}
