class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!= t.length())return false;
        int s1 =0;
        int s2 = 0;
        char[] schar = s.toCharArray();
        char[] tchar = t.toCharArray();
        Arrays.sort(schar);
        Arrays.sort(tchar);
      for (int i = 0; i < schar.length; i++) {
            if(schar[s1]!=tchar[s2]){
                return false;
            } 
            s1++;
            s2++;
        }
        return true;
        
    }
}
