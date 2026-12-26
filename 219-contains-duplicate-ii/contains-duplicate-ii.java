class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
       // Key: the number, Value: the most recent index where we saw it
       Map<Integer, Integer> lastSeen= new HashMap<>();
       for(int i=0;i<nums.length;i++){
        int current = nums[i];
        if(lastSeen.containsKey(current)){
            int prevIndex=lastSeen.get(current);
            if(i-prevIndex<=k){
              return true;
            }
        }
        // Store (or overwrite) with the latest index
        lastSeen.put(current, i);
       } 
       return false;
    }
}