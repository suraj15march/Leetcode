class Solution {
    public int findCenter(int[][] edges) {
        int a = edges[0][0], b = edges[0][1], count=0;
        for(int[] edge: edges){
            if(edge[0] == a || edge[1] == a) count++;
        }
        return count == edges.length? a:b;
    }
}