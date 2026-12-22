class Solution {
    public int minDeletion(String s, int k) {
        int ans = 0;
        int[] map = new int[26];
        for(char ch: s.toCharArray()){
            map[ch-'a']++;
        }
        Arrays.sort(map);
        for(int i=0; i<26-k; i++){
            ans += map[i];
        }
        return ans;
    }
}