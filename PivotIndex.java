public class PivotIndex {
    public static int pivotIndex(int[] nums) {
        int total = 0;

        for (int i = 0; i < nums.length; i++) {
            total += nums[i];
        }

        int left = 0;

        for (int i = 0; i < nums.length; i++) {
            int current = nums[i];
            int right = total - current - left;

            if (right == left) {
                return i;
            }

            left += nums[i];
        }

        return -1;
    }

    public static void main(String[] args) {
        int[] nums = {1, 7, 3, 6, 5, 6};

        System.out.println(pivotIndex(nums));
    }
}