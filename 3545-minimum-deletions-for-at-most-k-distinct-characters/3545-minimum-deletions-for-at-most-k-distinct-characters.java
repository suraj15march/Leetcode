class Solution {
    public int minDeletion(String s, int k) {
        int ans = 0;
        int[] map = new int[26];
        for(char ch: s.toCharArray()){
            map[ch-'a']++;
        }
        Arrays.sort(map);
        for(int i=25-k; i>=0 && map[i]>0; i--){
            ans += map[i];
        }
        return ans;
    }
}