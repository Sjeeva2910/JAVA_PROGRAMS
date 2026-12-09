class ThirdMaximumNumber {
    public int thirdMax(int[] nums) {
        long third = Long.MIN_VALUE;
        long second = Long.MIN_VALUE;
        long first = Long.MIN_VALUE;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > first) {
                third = second;
                second = first;
                first = nums[i];
            }
            else if (nums[i] > second && nums[i] < first) {
                third = second;
                second = nums[i];
            }
            else if (nums[i] > third && nums[i] < second) {
                third = nums[i];
            }
        }

        if (third == Long.MIN_VALUE) {
            return (int) first;
        }
        else {
            return (int) third;
        }
    }

    public static void main(String[] args) {
        ThirdMaximumNumber obj = new ThirdMaximumNumber();

        int[] nums = {2, 2, 3, 1};

        System.out.println(obj.thirdMax(nums));
    }
}