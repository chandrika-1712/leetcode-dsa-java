class Solution {
    public boolean wordPattern(String pattern, String s) {
        String[] str=s.split(" ");
        HashMap<Character,String> hm=new HashMap<>();
        HashSet<String> used=new HashSet<>();
         if (pattern.length() != str.length) {
            return false;
        }
        for(int i=0;i<pattern.length();i++){
            if(hm.containsKey(pattern.charAt(i))){
               if(!hm.get(pattern.charAt(i)).equals(str[i]))
                return false;
            }
            else{
                if(used.contains(str[i])){
                    return false;
                }
                used.add(str[i]);
                hm.put(pattern.charAt(i),str[i]);
            }
        }
        return true;
    }
}