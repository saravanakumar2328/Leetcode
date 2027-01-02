class Solution {
    public int candy(int[] ratings) {
        int[] can=new int[ratings.length];
        for(int i=0;i<can.length;i++){
            can[i]=1;
        }
        for(int i=1;i<can.length;i++){
            if(ratings[i]>ratings[i-1]){
                can[i]=can[i-1]+1;
            }
        }
         for(int i=can.length-2;i>-1;i--){
            if(ratings[i]>ratings[i+1]){
                can[i]=Math.max(can[i],can[i+1]+1);
            }
        }
        int sum=0;
         for(int i=0;i<can.length;i++){
            sum+=can[i];
        }
        return sum;
    }
}