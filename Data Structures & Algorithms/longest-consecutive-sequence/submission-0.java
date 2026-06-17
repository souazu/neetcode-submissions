class Solution {
    public int longestConsecutive(int[] nums) {
        int longest =0 ;
        HashSet<Integer> uniqueset = new HashSet<Integer>();
        for(int num: nums){
            uniqueset.add(num);
        }

        for(int num: nums){
            int length = 1;
            int current = num;
            if(!uniqueset.contains(num-1)){
                while(uniqueset.contains(current+1)){
                    current++;
                    length++;
                }

            longest = Math.max(longest,length);
            }
        }
        return longest;


        }

    
}
