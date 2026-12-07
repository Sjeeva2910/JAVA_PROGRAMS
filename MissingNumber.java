import java.util.Arrays;

class MissingNumber {

    public int missingNumber(int[] nums) {
        Arrays.sort(nums);

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != i) {
                return i;
            }
        }

        return nums.length;
    }

    public static void main(String[] args) {

        MissingNumber obj = new MissingNumber();

        int[] nums = {3, 0, 1};

        int result = obj.missingNumber(nums);

        System.out.println(result);
    }
}