class Solution {
    public int[] twoSum(int[] nums, int target) {
        // for(int i = 0; i < nums.length; i++) {
        //     for(int j = i+1 ; j < nums.length; j++) {
        //         if(nums[i] + nums[j] == target) {
        //             return new int[]{i,j};
        //         }
        //     }
        // }
        // return new int[]{-1,-1};
        int n = nums.length;
        HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();
        
        for(int i = 0; i < n; i++) {
            int d = target - nums[i];
            if(map.containsKey(d)) {
                return new int[]{i,map.get(d)};
            }else {
                map.put(nums[i],i);
            }
        }
        return new int[]{-1,-1};
    }
}

// import java.util.*;
// public class Main{
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int[] arr = new int[n];
//         for(int i = 0; i < n; i++) {
//             arr[i] = sc.nextInt();
//         }
//         int target = sc.nextInt();

//         HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();
//         for(int i = 0; i < n; i++) {
//             int diff = target - nums[i];
//             if(map.containsKey(diff)) {
//                 return new int[]{i,map.get(diff)};
//             }else {
//                 map.put(nums[i], i);
//             }
//         }

//         return new int[]{-1, -1};
//     }
// }