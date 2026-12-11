class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> curr =  new ArrayList<>();
        backtrack(0,nums,curr,res);
        return res;
    }
    public void backtrack(int idx, int[] nums, List<Integer> curr, List<List<Integer>> res){
        if(idx==nums.length){
            res.add(new ArrayList<>(curr));
            return;
        }
        //pick
        curr.add(nums[idx]);
        backtrack(idx+1,nums,curr,res);
        //remove
        curr.remove(curr.size()-1);
        //nopick
        backtrack(idx+1,nums,curr,res);

    }
}