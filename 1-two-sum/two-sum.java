class Solution {
    public int[] twoSum(int[] nums, int target) {       

        Map<Integer, Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int needed = target-nums[i];
            if(map.containsKey(needed)){
               return new int[] {map.get(needed),i};
            }
            map.put(nums[i],i);
        }

        return new int []{};
        // for(int i =0;i<nums.length-1;i++){
        //     for(int j= i+1;j<=nums.length-1;j++){
        //         if(nums[i]+nums[j]==target){
        //             int arr[] = {i,j};
        //             return arr;
        //         }
        //     }
        // }
        // return null;
    }
}
// This is my first Leetcode solution.