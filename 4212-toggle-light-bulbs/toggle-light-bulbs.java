class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] arr = new int[101];
        for (Integer bulb : bulbs) {
            arr[bulb] += 1;
        }
        bulbs.clear();
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 != 0) {
                bulbs.add(i);
            }
        }
        return bulbs;
    }
}