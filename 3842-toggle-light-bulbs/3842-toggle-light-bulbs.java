class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] bulbsState = new boolean[101];
        for(int bulb: bulbs){
            bulbsState[bulb] = !bulbsState[bulb];
        }
        List<Integer>result = new ArrayList<>();
        for(int i=1;i<=100;i++){
            if(bulbsState[i]) result.add(i);
        }
        return result;
    }
}