class Solution {
    public void f(int i,int target,List<Integer> temp,List<List<Integer>> ans,int[] arr){
        if(target==0){
            ans.add(new ArrayList<>(temp));
            return;
        }
        if(i==arr.length) return ;

        if(arr[i]<=target){
            temp.add(arr[i]);
        f(i,target-arr[i],temp,ans,arr);
        temp.remove(temp.size()-1);
        }
        f(i+1,target,temp,ans,arr);
    }
    public List<List<Integer>> combinationSum(int[] arr, int target) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> temp=new ArrayList<>();
        f(0,target,temp,ans,arr);
        return ans;
    }
}