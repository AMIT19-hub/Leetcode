class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            freq[ch - 'a'] += 1;
        }
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for (int val : freq) {
            minHeap.add(val);
        }
        int minDel = 0;
        while (minHeap.size() > k) {
            minDel += minHeap.poll();
        }
        return minDel <= 0 ? 0 : minDel;
    }
}