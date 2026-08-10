class Solution {
    public List<List<Integer>> permute(int[] nums) {
          List<List<Integer>> ans = new ArrayList<>();
            getPerms(nums, 0, ans);
            return ans;
    }
    void getPerms(int[] nums, int idx, List<List<Integer>> ans) {

        // Base case
        if (idx == nums.length) {
            List<Integer> temp = new ArrayList<>();

            for (int num : nums) {
                temp.add(num);
            }
            ans.add(temp);
            return;
        }
    // Try every element at position idx
        for (int i = idx; i < nums.length; i++) {

            // Choose ith element for idx position
            swap(nums, idx, i);

            // Move to next position
            getPerms(nums, idx + 1, ans);

            // Backtrack
            swap(nums, idx, i);
        }

    }
    void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}