class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        int n = nums.length;
        boolean seen [] = new boolean [n+1];

        for(int num: nums){
             seen[num] = true;

        }
List<Integer>Result = new ArrayList<>();
        for(int i=1;i<=n;i++){
            if(!seen[i]){
                Result.add(i);
            }
        }

        return Result;
    }
}