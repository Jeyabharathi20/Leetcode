class Solution {
    public int minSwaps(int[] nums) {
        int n=nums.length;
        int ones=0;
        for(int x : nums){
            if(x==1){
                ones++;
            }
        }
        int zeros=0;
        for(int i=0;i<ones;i++){
            if(nums[i]==0){
                zeros++;
            }
        }
        int answer=zeros;
        for(int i=ones;i<n+ones;i++){
            if(nums[(i-ones)%n]==0){
                zeros--;
            }
            if(nums[i%n]==0){
                zeros++;
            }
            answer=Math.min(answer,zeros);
        }
        return answer;
    }
}