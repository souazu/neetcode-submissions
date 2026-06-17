class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> anagramMap = new HashMap<String, List<String>>();
        for(String str: strs){
            char[] sortedStr = str.toCharArray();
            Arrays.sort(sortedStr);
            String sortStr = new String(sortedStr);          
            List<String> anagramList = null;
            if(anagramMap.containsKey(sortStr)){
                anagramList = anagramMap.get(sortStr);
            }else{
                anagramList = new ArrayList<String>();
            }
             anagramList.add(str);
             anagramMap.put(sortStr,anagramList);
        }
        List<List<String>> outputAnagramList = new ArrayList<List<String>>();
        for(Map.Entry<String,List<String>> pair: anagramMap.entrySet()){
           outputAnagramList.add(pair.getValue());     
        }
        return outputAnagramList;
    }
}
