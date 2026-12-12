import java.util.Arrays;

class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        long maxVal = 100000L;

        long p1 = (long) nums[n - 1] * nums[n - 2] * maxVal;
        long p2 = (long) nums[0] * nums[1] * maxVal;
        long p3 = (long) nums[0] * nums[n - 1] * -maxVal;
        long p4 = (long) nums[n - 1] * nums[n - 2] * nums[n - 3];
        long p5 = (long) nums[0] * nums[1] * nums[n - 1];

        return Math.max(p1, Math.max(p2, Math.max(p3, Math.max(p4, p5))));
    }
}