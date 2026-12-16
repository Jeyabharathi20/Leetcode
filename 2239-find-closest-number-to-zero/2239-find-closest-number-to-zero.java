class Solution {
    public int findClosestNumber(int[] nums) {
        int min=Math.abs(nums[0]);
        int result=nums[0];
        for(int i=0;i<nums.length;i++){
            int num=Math.abs(nums[i]);
            if(num<min){
                min=num;
                result=nums[i];
            }
           else if(num==min && nums[i]>result){
            result=nums[i];
           }
        }
        return result;
    }
}