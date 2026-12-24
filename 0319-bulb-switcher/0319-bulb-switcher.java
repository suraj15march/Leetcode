class Solution {
    public int bulbSwitch(int n) {
        return (int) Math.sqrt(1.0*n);
        // boolean[] arr = new boolean[n+1];
        // for(int i=2; i<n+1; i++){
        //     for(int j=i; j<n+1; j=j+i){
        //         arr[j] = !arr[j];
        //     }
        // }
        // int count = 0;
        // for(int i=1; i<=n; i++){
        //     if(!arr[i]) count++;
        // }
        // return count;
    }
}