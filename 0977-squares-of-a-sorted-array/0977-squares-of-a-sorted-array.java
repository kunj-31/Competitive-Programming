
class Solution {
    public int[] sortedSquares(int[] nums) {

        int n = nums.length;
        int[] result = new int[n];

        int i = 0;
        int j = n - 1;
        int k = n - 1;

        while (i <= j) {

            int squareLeft = nums[i] * nums[i];
            int squareRight = nums[j] * nums[j];

            if (squareLeft > squareRight) {
                result[k] = squareLeft;
                i++;
            } else {
                result[k] = squareRight;
                j--;
            }

            k--;
        }

        return result;
    }
}
