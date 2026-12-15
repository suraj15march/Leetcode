class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> ans = new ArrayList<>();
        Map<String, List<String>> map = new HashMap<>();
        for(String str: strs){
            char[] chars = str.toCharArray();
            Arrays.sort(chars);
            String s = new String(chars);
            map.computeIfAbsent(s, k -> new ArrayList());
            map.get(s).add(str);
        }
        for(List<String>list: map.values()){
            ans.add(list);
        }
        return ans;
    }
}