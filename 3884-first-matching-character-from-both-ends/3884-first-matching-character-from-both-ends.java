class Solution {
    public int firstMatchingIndex(String s) {
        int n=s.length();
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            char d=s.charAt(n-i-1);
            if(c==d){
                return i;
            }
        }
        return -1;
    }
}