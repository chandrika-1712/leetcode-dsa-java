class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> hm=new HashMap<>();
        for(char ch:s.toCharArray()){
            hm.put(ch,hm.getOrDefault(ch,0)+1);
        }
        ArrayList<Integer> al=new ArrayList<>();
        for(int num:hm.values()){
            al.add(num);
        }
        Collections.sort(al);
        int ans=0;
        for(int i=0;i<al.size()-k;i++){
            ans+=al.get(i);
        }
        return ans;
    }
}