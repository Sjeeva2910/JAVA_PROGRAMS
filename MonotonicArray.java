
public class MonotonicArray {

    public static boolean isMonotonic(int[] nums) {
        int first = nums[0];
        int last = nums[nums.length - 1];

        if (first <= last) {
            for (int i = 1; i < nums.length; i++) {
                if (first <= nums[i]) {
                    first = nums[i];
                    continue;
                } else {
                    return false;
                }
            }
        } 
        else if (last <= first) {
            for (int i = 1; i < nums.length; i++) {
                if (first >= nums[i]) {
                    first = nums[i];
                    continue;
                } else {
                    return false;
                }
            }
        }

        return true;
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 2, 3};

        boolean result = isMonotonic(nums);

        System.out.println(result);
    }
}
