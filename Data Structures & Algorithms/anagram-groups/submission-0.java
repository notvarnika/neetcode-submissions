class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String , List<String>> labels = new HashMap<>();    
        for(String str :strs){
            char[] word = str.toCharArray();
            Arrays.sort(word);
            if(!labels.containsKey(String.valueOf(word))){
                labels.put(String.valueOf(word), new ArrayList<>());
            } 
            
                labels.get(String.valueOf(word)).add(str);
        
        }
        return new ArrayList<>(labels.values());
    }
}
