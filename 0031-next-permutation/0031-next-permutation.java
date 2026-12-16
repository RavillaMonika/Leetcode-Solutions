class Solution {
    public void nextPermutation(int[] nums) {

        int pivot = -1;

        // Step 1: Find pivot
        for (int i = nums.length - 2; i >= 0; i--) {
            if (nums[i] < nums[i + 1]) {
                pivot = i;
                break;
            }
        }

        // Step 2: Find next greater element and swap
        if (pivot != -1) {
            for (int i = nums.length - 1; i > pivot; i--) {
                if (nums[i] > nums[pivot]) {

                    int temp = nums[pivot];
                    nums[pivot] = nums[i];
                    nums[i] = temp;

                    break;
                }
            }
        }

        // Step 3: Reverse from pivot+1 to end
        int left = pivot + 1;
        int right = nums.length - 1;

        while (left < right) {

            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;

            left++;
            right--;
        }
    }
}