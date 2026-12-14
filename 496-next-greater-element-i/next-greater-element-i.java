class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        for (int i = 0; i < nums1.length; i++) {
            boolean elemFound = false;
            for (int j = 0; j < nums2.length; j++) {
                if (nums1[i] == nums2[j]) {
                    elemFound = true;
                }
                if (elemFound && nums2[j] > nums1[i]) {
                    nums1[i] = nums2[j];
                    break;
                }
                if (elemFound && j == nums2.length - 1) {
                    nums1[i] = -1;
                }
            }
            if (!elemFound) {
                nums1[i] = -1;
            }

        }
        return nums1;
    }
}