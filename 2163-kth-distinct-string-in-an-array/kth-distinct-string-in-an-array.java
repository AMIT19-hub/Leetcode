class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String,Integer> map=new HashMap<>();
        for(String str:arr){
            if(map.containsKey(str)){
                map.put(str,-1);
            }else{
                map.put(str,1);
            }
        }
        int count=0;
        for(String str:arr){
            
            if(map.get(str)==1){
                count++;
            }
            if(count==k){
                return str;
            }
        }
        return "";
    }
}