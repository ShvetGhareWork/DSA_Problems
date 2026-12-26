class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] bool = new boolean[101];
        List<Integer> result = new ArrayList<>();

        for(int bulb : bulbs) 
            bool[bulb] = !bool[bulb];

        for(int i = 0; i < 101; i++) 
            if(bool[i]) result.add(i);
        
        return result;
    }
}