class Solution {
    public int findCenter(int[][] edges) {
        int[] freq = new int[edges.length + 2];
        for (int i = 0; i < edges.length; i++) {
            for (int j = 0; j < edges[i].length; j++) {
                int val = edges[i][j];
                freq[val] += 1;
            }
        }
        int maxIdx = 0;
        for (int i = 0; i < freq.length; i++) {
            if (freq[i] > freq[maxIdx]) {
                maxIdx = i;
            }
        }
        return maxIdx;
    }
}