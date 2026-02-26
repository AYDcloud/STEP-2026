import java.util.*;

public class TransactionAnalyzer {
    public List<int[]> twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        List<int[]> result = new ArrayList<>();

        for (int num : nums) {
            if (map.containsKey(target - num)) {
                result.add(new int[]{num, target - num});
            }
            map.put(num, 1);
        }
        return result;
    }
}
