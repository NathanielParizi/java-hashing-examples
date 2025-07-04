import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class HashingExamples {
    static boolean containsDuplicate(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        for (int num : nums) {
            if (!seen.add(num)) {
                return true;
            }
        }
        return false;
    }

    static int[] twoSum(int[] nums, int target) {
        Map<Long, Integer> indexByValue = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            long needed = (long) target - nums[i];
            Integer earlierIndex = indexByValue.get(needed);
            if (earlierIndex != null) {
                return new int[] {earlierIndex, i};
            }
            indexByValue.put((long) nums[i], i);
        }
        return new int[0];
    }

    public static void main(String[] args) {
        System.out.println(containsDuplicate(new int[] {4, 2, 4}));
        System.out.println(containsDuplicate(new int[] {4, 2, 7}));
        System.out.println(Arrays.toString(twoSum(new int[] {3, 3}, 6)));
    }
}
