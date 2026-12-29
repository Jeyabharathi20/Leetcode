class Solution {
    public int[] sortEvenOdd(int[] nums) {
        int[] result=new int[nums.length];
        for(int i=0;i<nums.length;i++){
           for(int j=1;j<nums.length-2;j+=2){

                if(nums[j+2]>nums[j]){
                    int temp=nums[j];
                    nums[j]=nums[j+2];
                    nums[j+2]=temp;
                }
            
           }
        }
        for(int i=0;i<nums.length;i++){
            for(int j=0;j<nums.length-2;j+=2){
               
                    if(nums[j+2]<nums[j]){
                        int temp=nums[j];
                        nums[j]=nums[j+2];
                        nums[j+2]=temp;
                    }
                
            }
        }
        return nums;
    }
}