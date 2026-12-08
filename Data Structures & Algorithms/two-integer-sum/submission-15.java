class Solution {
    public int[] twoSum(int[] nums, int target) {
           HashMap<Integer ,Integer>  map  = new HashMap<>();

           int left  =  0 ; 
           
          while(left<nums.length){

              int sum  =   target-nums[left];
              if(map.containsKey(sum)){
                   return new int[]{map.get(sum) ,  left};
              }
              map.put(nums[left] ,  left);
              left++;
          }
          return new int[]{-1, -1};
    }
}
