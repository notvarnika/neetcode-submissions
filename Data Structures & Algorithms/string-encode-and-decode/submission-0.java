class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for(String str :strs){
            sb.append(str.length()).append('#').append(str);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> deco = new ArrayList<>();
        int i =0;
        while(i<str.length()){
            int idx = str.indexOf('#', i);
            int len = Integer.parseInt(str.substring(i,idx));
            int start = idx+1;
            deco.add(str.substring(start, start+len));
            i= start+len;
        }
        return deco;
        
    }
}
