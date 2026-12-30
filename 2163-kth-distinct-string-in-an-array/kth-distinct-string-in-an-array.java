class Solution {
    public String kthDistinct(String[] arr, int k) {
        LinkedHashMap<String,Integer> hm=new LinkedHashMap<>();
        if(arr.length<k)
         return "";
        for(String s:arr){
            hm.put(s,hm.getOrDefault(s,0)+1);
        }
        for(String s:hm.keySet()){
            if(hm.get(s)==1)
             k--;
            if(k==0)
             return s;
        }
        return "";
    }
}