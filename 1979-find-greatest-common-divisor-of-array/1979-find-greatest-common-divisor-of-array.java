class Solution {
    public int findGCD(int[] nums) {
         int a=Integer.MAX_VALUE,b=Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
              a=Math.min(nums[i],a);
              b=Math.max(nums[i],b);
        }
        while(b!=0){
            int temp=b;
            b=a%b;
            a=temp;
        }
        return a;
    }
}