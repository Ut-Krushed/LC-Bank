class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {

        Arrays.sort(candidates);

        List<List<Integer>> ans = new ArrayList<>();

        backtrack(candidates, target, 0, new ArrayList<>(), ans);

        return ans;
    }

    void backtrack(int[] arr, int target, int start,
                   List<Integer> curr,
                   List<List<Integer>> ans) {

        if (target == 0) {
            ans.add(new ArrayList<>(curr));
            return;
        }

        for (int j = start; j < arr.length; j++) {

            // Skip duplicates
            if (j > start && arr[j] == arr[j - 1])
                continue;

            // Since array is sorted, no need to continue
            if (arr[j] > target)
                break;

            curr.add(arr[j]);

            // j + 1 because each element can be used only once
            backtrack(arr, target - arr[j], j + 1, curr, ans);

            curr.remove(curr.size() - 1);
        }
    }
}