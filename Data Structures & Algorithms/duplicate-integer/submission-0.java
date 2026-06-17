class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> uniqueList = new HashSet<Integer>();
        for(int i=0;i<nums.length;i++){
            if(uniqueList.contains(nums[i])){
                return true;
            }else{
                uniqueList.add(nums[i]);
            }
        }
        return false;
    }
}