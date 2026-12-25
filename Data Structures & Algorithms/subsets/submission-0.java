class Solution {

    public List<List<Integer>> subsets(int[] nums) {

        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> sub = new ArrayList<>();

        backtrack(nums, 0, sub, ans);

        return ans;
    }

    private void backtrack(int[] nums, int ind,
                           List<Integer> sub,
                           List<List<Integer>> ans) {

        if (ind == nums.length) {
            ans.add(new ArrayList<>(sub));
            return;
        }

        // Include current element
        sub.add(nums[ind]);

        backtrack(nums, ind + 1, sub, ans);

        // Backtrack
        sub.remove(sub.size() - 1);

        // Exclude current element
        backtrack(nums, ind + 1, sub, ans);
    }
}