
class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> map = new HashMap<>();

        int n = operations.length;
        int m = nums.length;

        for (int i = 0; i < m; i++) {
            map.put(nums[i], i);
        }

        for (int i = 0; i < n; i++) {
            int oldValue = operations[i][0];
            int newValue = operations[i][1];

            int idx = map.get(oldValue);

            nums[idx] = newValue;

            // Hash Map ko update kiya idhar
            map.remove(oldValue);
            map.put(newValue, idx);
        }
        return nums;
    }
}