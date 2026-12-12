class Solution {
    public long maxProduct(int[] nums) {
        long m1 = 0;
        long m2 = 0;
        for (int num : nums) {
            if (Math.abs(num) > m1) {
                m2 = m1;
                m1 = Math.abs(num);

            } else if (Math.abs(num) <= m1 && Math.abs(num) > m2) {

                m2 = Math.abs(num);

            }
        }
        return m1 * m2 * 100000;
    }
}