import java.util.*;

class Solution {
    public int minSubarray(int[] nums, int p) {

        HashMap<Integer, Integer> map = new HashMap<>();

        int total = 0;

        for (int i = 0; i < nums.length; i++) {
            total = (total + nums[i]) % p;
        }

        int rem = total;

        if (rem == 0) {
            return 0;
        }

        map.put(0, -1);

        int sum = 0;
        int min = nums.length;

        for (int i = 0; i < nums.length; i++) {

            sum = (sum + nums[i]) % p;

            int target = (sum - rem + p) % p;

            if (map.containsKey(target)) {
                min = Math.min(min, i - map.get(target));
            }

            map.put(sum, i);
        }

        return min == nums.length ? -1 : min;
    }
}