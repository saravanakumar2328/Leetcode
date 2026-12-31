class Solution {
    public int findCenter(int[][] edges) {
        int v=edges[0][0];
          int g=edges[0][1];
        if(edges[1][0]==v){
            return v;
        }
        if(edges[1][1]==v){
            return v;
        }
        if(edges[1][0]==g){
            return g;
        }
       
        return g;
        


          
        
        
    }
}