class Solution {
    public int[] twoSum(int[] numbers, int target) {
        
        // HashMap<Integer, Integer> map = new HashMap<>();

        // for (int i = 0; i < numbers.length; i++) {
        //     int diff = target - numbers[i];
        //     if(map.containsKey(diff)) {
        //         return new int[]{Math.min(i,map.get(diff)) + 1, Math.max(i,map.get(diff)) + 1};
        //     }else {
        //         map.put(numbers[i], i);
        //     }
        // }
        // return new int[]{-1,-1};

        int l = 0;
        int r = numbers.length - 1;
        int[] ans = new int[2];

        while (l < r) {
            int sum = numbers[l] + numbers[r];
            if(sum == target) {
                ans[0] = l + 1;
                ans[1] = r + 1;
                return ans;
            }else if(sum < target) {
                l++;
            }else {
                r--;
            }
        }
        return ans;
    }
}