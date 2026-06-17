class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> freqMap = new HashMap<Integer, Integer>();
        for(int i=0;i<nums.length;i++){
            int num = nums[i];
            freqMap.put(num, freqMap.getOrDefault(num, 0)+1);
        }

        List<Integer>[] freqArray = new ArrayList[nums.length+1];

        for(Map.Entry<Integer,Integer> pair: freqMap.entrySet()){
            Integer key = pair.getKey();
            Integer value = pair.getValue();

            if(freqArray[value]==null){
                freqArray[value] = new ArrayList<Integer>();
            }
            freqArray[value].add(key);
        }

        int[] ktopelementarray =  new int[k];
        int index = 0;
        for(int i = freqArray.length-1;i>=0;i--){
             if(freqArray[i]!=null){
                List<Integer> list = freqArray[i];
                for(int j=0;j<list.size();j++){
                    if(index<k){
                    ktopelementarray[index] = list.get(j);
                    index++;
                    }if(index==k) break;   
                }
                
             }   
        }

        return ktopelementarray;



    }
}
