class Solution {
    public int[] shuffle(int[] nums, int n) {

        int[] a = new int[n * 2];

        int j = 0;

        for (int i = 0; i < n; i++) {

            a[j++] = nums[i];
            a[j++] = nums[n + i];

        }

        return a;
    }
}