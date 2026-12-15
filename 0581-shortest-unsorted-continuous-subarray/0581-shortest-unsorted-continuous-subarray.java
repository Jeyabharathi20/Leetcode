class Solution {
    public int findUnsortedSubarray(int[] nums) {
       int min=Integer.MAX_VALUE;
       int max=Integer.MIN_VALUE;
       for(int i=0;i<nums.length-1;i++){
          if(nums[i]>nums[i+1]){
            max=Math.max(max,nums[i]);
            min=Math.min(min,nums[i+1]);
          }
       }
       if(min==Integer.MAX_VALUE) return 0;
       int left=0,right=nums.length-1;
       while(nums[left]<=min) left++;
       while(nums[right]>=max) right--;

       return right-left+1;
    }
}