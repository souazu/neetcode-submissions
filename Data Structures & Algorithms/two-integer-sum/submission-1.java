class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> map = new HashMap<Integer,Integer>();
        int[] output = new int[2];
        for(int i=0;i<nums.length;i++){
            int diff = target - nums[i];
            if(map.containsKey(diff)){
                if(i<map.get(diff))
                {
                    output[0] = i;
                    output[1] = map.get(diff);
                }else{
                    output[0] = map.get(diff);
                    output[1] =i;
                }
            }
            map.put(nums[i],i);
                
        }
        return output;

    }
}
