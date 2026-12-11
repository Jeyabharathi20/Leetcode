class Solution {
    int product(int[] nums,int start,int end){
        int product=1;
        for(int i=start;i<=end;i++){
        product*=nums[i];
        }
        return product;
    }
    int gcd(int a,int b){
       while(b!=0){
        int temp=b;
        b=a%b;
        a=temp;
       }
       return a;
    }
    int findGCD(int[] nums,int start,int end){
           int result=nums[start];
           for(int i=start+1;i<=end;i++){
            result=gcd(result,nums[i]);
           }
           return result;
    }
    int lcm(int a,int b){
         return (a*b)/gcd(a,b);
    }
     int findLCM(int[] nums,int start,int end){
           int result=nums[start];
           for(int i=start+1;i<=end;i++){
            result=lcm(result,nums[i]);
           }
           return result;
    }
    public int maxLength(int[] nums) {
        int maxLen=0;
        for(int i=0;i<nums.length;i++){
            for(int j=i;j<nums.length;j++){
                long p=product(nums,i,j);
                int g=findGCD(nums,i,j);
                long l=findLCM(nums,i,j);

                if(p==g*l){
                    maxLen=Math.max(maxLen,j-i+1);
                }
            }
        }
        return maxLen;
    }
}