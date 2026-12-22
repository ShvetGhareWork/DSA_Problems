class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> b - a);

        for(int stone : stones) pq.add(stone);

        while(pq.size() > 1) {
            int largest = pq.remove();
            int secondLargest = pq.remove();
            int nStone = largest - secondLargest;

            if(nStone != 0) pq.add(nStone);
        } 

        if(pq.size() == 0) return 0;
        else return pq.remove();
    }
}