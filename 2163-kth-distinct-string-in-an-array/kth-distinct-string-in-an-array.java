class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> map=new HashMap<>();

        for(int i=0;i<arr.length;i++){
            if(!map.containsKey(arr[i])){
                map.put(arr[i],1);
            }
            else{
                int j=map.get(arr[i])+1;
                map.put(arr[i],j);
            }


            
        }
        int j=0;
        for(int i=0;i<arr.length;i++){
            if(map.get(arr[i])==1){
                j++;
                if(j==k){
                    return arr[i];
                }
            }

        }
        return "";

        
    }
}