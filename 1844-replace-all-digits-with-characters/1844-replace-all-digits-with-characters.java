class Solution {
    public String replaceDigits(String s) {
        String result="";
        for(int i=0;i<s.length();i+=2){
            result+=s.charAt(i);
            if(i+1<s.length()){
            char letter=s.charAt(i);
            char digit=s.charAt(i+1);
             result+=(char)(letter+(digit-'0'));
            }
        }
          return result;
    }

}
