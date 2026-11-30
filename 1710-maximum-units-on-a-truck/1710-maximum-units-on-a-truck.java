class Solution {
    public int maximumUnits(int[][] boxTypes, int truckSize) {
        // Sort by units per box, descending
        Arrays.sort(boxTypes, (a, b) -> b[1] - a[1]);

        int result = 0;

        for (int[] box : boxTypes) {
            if (truckSize == 0) break;

            int boxesToLoad = Math.min(box[0], truckSize); // take as many as fit
            result += boxesToLoad * box[1];                 // total units from those boxes
            truckSize -= boxesToLoad;                       // reduce remaining space
        }

        return result;
    }
}   