class Solution {
    public int secondHighest(String s) {
        int first = -1, second = -1;
        for(char ch: s.toCharArray()){
            if(ch <'0' || ch > '9') continue;
            int t = ch-'0';
            System.out.println(t);
            if(t>first){
                second = first;
                first = t;
            }
            if(t>second && t!=first){
                second = t;
            }
        }
        System.out.println(first);
        System.out.println(second);
        return second;
    }
}