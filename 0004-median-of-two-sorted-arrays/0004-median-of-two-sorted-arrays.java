class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int[] nums3 = new int [nums1.length + nums2.length];
        System.arraycopy(nums1, 0, nums3, 0, nums1.length);
        System.arraycopy(nums2, 0, nums3, nums1.length, nums2.length);
        int n = nums3.length;
        Arrays.sort(nums3);
        if(n % 2==0){
            double mid1 = nums3[n/2-1];
            double mid2 = nums3[n/2];
            return (mid1 + mid2) / 2.0;
        }
        else{
            return nums3[n/2];
        }
    }
}
        