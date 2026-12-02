class Solution {
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for(int num : nums){
            // if(set.contains(num)){
            //     return true;
            // }
            // set.add(num);
            
            // If add returns false, it means num was already present! 
            if (!set.add(num)) { 
                return true; 
            }
        }
        return false;
    }
}