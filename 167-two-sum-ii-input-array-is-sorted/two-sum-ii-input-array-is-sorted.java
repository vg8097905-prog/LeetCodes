class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int left =0;
        int right=numbers.length-1;
        
            while(left<right){
            int sum = numbers[left]+numbers[right];
            if(sum==target){
                return new int []{left+1,right+1};
            }
             
            else if(sum>target){
                right--;// sum is too big
            }

            if(sum<target){
                left++;// sum is too small
            }
        }
        return new int[]{};
    }
}