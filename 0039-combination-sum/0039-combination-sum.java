class Solution {

    Set<List<Integer>> set = new HashSet<>();

    public List<List<Integer>> combinationSum(int[] candidates, int target) {

        List<List<Integer>> ans = new ArrayList<>();
        getAllCombinations(candidates, 0, target, ans, new ArrayList<>());
        return ans;
    }

    void getAllCombinations(int[] arr, int idx, int target,
                            List<List<Integer>> ans,
                            List<Integer> combination) {

        if (idx == arr.length || target < 0) {
            return;
        }

        if (target == 0) {
            if (!set.contains(combination)) {
                ans.add(new ArrayList<>(combination));
                set.add(new ArrayList<>(combination));
            }
            return;
        }

        // Pick current element once
        combination.add(arr[idx]);

        // Single pick -> move to next index
        getAllCombinations(arr, idx + 1, target - arr[idx], ans, combination);

        // Multiple picks -> stay at same index
        getAllCombinations(arr, idx, target - arr[idx], ans, combination);

        combination.remove(combination.size() - 1);

        // Not Pick
        getAllCombinations(arr, idx + 1, target, ans, combination);
    }
}