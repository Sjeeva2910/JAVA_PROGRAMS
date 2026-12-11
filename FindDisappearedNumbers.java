import java.util.*;

public class FindDisappearedNumbers {

    public static List<Integer> findDisappearedNumbers(int[] nums) {

        boolean[] arr = new boolean[nums.length + 1];

        for (int num : nums) {
            arr[num] = true;
        }

        ArrayList<Integer> ans = new ArrayList<>();

        for (int i = 1; i < arr.length; i++) {
            if (!arr[i]) {
                ans.add(i);
            }
        }

        return ans;
    }

    public static void main(String[] args) {

        int[] nums = {2, 2, 3, 1};

        List<Integer> result = findDisappearedNumbers(nums);

        System.out.println("Missing Numbers: " + result);
    }
}