class Solution {
    public long maxProduct(int[] nums) {
        int max1 = 0, max2 = 0;
        int n = nums.length;

        for (int num : nums) {

            int absNum = Math.abs(num);
            if (absNum >= max1) {
                max2 = max1;
                max1 = absNum;
            } else if (absNum > max2) {
                max2 = absNum;
            }
        }

        return 100000L * max1 * max2; 
    }
}