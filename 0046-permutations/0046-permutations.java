class Solution {
   public void f(int l,List<Integer> temp,int[] vis,int[] nums,List<List<Integer>> ans){
    if(l==nums.length){
        ans.add(new ArrayList<>(temp));
        return;
    }
    for(int i=0;i<nums.length;i++){
           if(vis[i]==1) continue;
           vis[i]=1;
           temp.add(nums[i]);
           f(l+1,temp,vis,nums,ans);
           temp.remove(temp.size()-1);
           vis[i]=0;
    }
   }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> temp=new ArrayList<>();
        int[] vis=new int[nums.length];
        f(0,temp,vis,nums,ans);
        return ans;
    }
}