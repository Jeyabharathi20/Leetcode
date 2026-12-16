class Solution {
    public void generate(int index,int[] nums,List<List<Integer>> result,List<Integer> current){
          if(index==nums.length){
            result.add(new ArrayList<>(current));
            return;
        }
        current.add(nums[index]);
        generate(index+1,nums,result,current);

        current.remove(current.size()-1);
        generate(index+1,nums,result,current);
      
    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result=new ArrayList<>();
        List<Integer> current=new ArrayList<>();
      
        generate(0,nums,result,current);

        return result;
    }
}