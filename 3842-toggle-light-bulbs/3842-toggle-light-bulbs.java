class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] status=new boolean[101];
        for(int i=0;i<bulbs.size();i++){
            int num=bulbs.get(i);
            status[num]=!status[num];
        }
        List<Integer> answer=new ArrayList<>();
        for(int i=1;i<=100;i++){
            if(status[i]){
                answer.add(i);
            }
        }
        return answer;

    }
}