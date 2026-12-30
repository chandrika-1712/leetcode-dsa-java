class Solution {
    public String kthDistinct(String[] arr, int k) {
        LinkedHashMap<String,Integer> hm=new LinkedHashMap<>();
        for(String s:arr){
            hm.put(s,hm.getOrDefault(s,0)+1);
        }
        int i=0;
        for(String s:hm.keySet()){
            if(hm.get(s)==1)
             i++;
            if(k==i)
             return s;
        }
        return "";
    }
}