class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int max = 0;
        int j = 1;
        int c = 0;
        for(int i = 0; i < nums.length; i++){
            if(nums[i] == j){
                j = nums[i];
                c++;
            }
            if(nums[i]!=j) c = 0;
            if(c>max) max = c;
        }
        return max;
    }
}