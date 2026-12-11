class Solution {
    public int removeDuplicates(int[] nums) {
        int c = 0;
        int i = 0;
        int j = 1;
        int n = nums.length;
        while(j < n) {
            
            if(nums[i] == nums[j]) {
                j++;
            }else {
                i++;
                c++;
                nums[i] = nums[j];
            }
        }
        return c + 1;
    }
}