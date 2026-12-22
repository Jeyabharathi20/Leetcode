class Solution {
    public int minDeletion(String s, int k) {
        int[] f=new int[256];
        int distinct=0;
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            f[c]++;
        }
        for(int i=0;i<256;i++){
            if(f[i]>0){
                distinct++;
        
            }
        }
        if(distinct<=k) return 0;
        Arrays.sort(f);

        int remove = distinct - k;
        int deletions = 0;

        for(int i = 0; i<256 && remove > 0; i++) {
            if(f[i] > 0) {
                deletions += f[i];
                remove--;
            }
        }

        return deletions;

    }
}