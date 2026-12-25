class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int maxI = 0;
        int count = 0;

        for(int i : nums) {
            if (i == 1) {
                count++;
                maxI = Math.max(maxI, count);
            } else {
                count = 0;
            }
        }
        return maxI;
    }
}