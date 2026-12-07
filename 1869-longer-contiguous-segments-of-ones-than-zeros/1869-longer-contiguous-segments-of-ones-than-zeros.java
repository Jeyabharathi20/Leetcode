class Solution {
    public boolean checkZeroOnes(String s) {
        int one=0,zero=0;
        int maxOne=0,maxZero=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch=='1'){
                one++;
                zero=0;
            }
            else{
                zero++;
                one=0;
            }
            maxOne=Math.max(maxOne,one);
            maxZero=Math.max(maxZero,zero);
        }
        return maxOne>maxZero ? true : false;
    }
}