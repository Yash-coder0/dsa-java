class Solution {
    public void moveZeroes(int[] nums) {
        // int k = 0;
        // int n = nums.length;
        // for(int i = 0; i < n; i++) {
        //     if(nums[i] != 0) {
        //         nums[k] = nums[i];
        //         k++;
        //     }
        // }
        // for(int j = k; j < n; j++) {
        //     nums[j] = 0;
        // }
        
        int i = 0;
        int j = 0;
        int n = nums.length;
        while(j < n) {
            if(nums[j] != 0) {
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                i++;
                j++;
            }else if(nums[j] == 0){
                j++;
            }
        }
    }
}