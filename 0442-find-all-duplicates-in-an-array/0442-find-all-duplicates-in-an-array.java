class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        List<Integer> list = new ArrayList<Integer>();

        int n = nums.length;
        HashSet<Integer> set = new HashSet<Integer>();
        for(int i = 0; i < n; i++) {
            if(set.contains(nums[i])) {
                list.add(nums[i]);
            }else {
                set.add(nums[i]);
            }
        }
        return list;

    }
}