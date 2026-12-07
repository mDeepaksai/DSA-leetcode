class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        int n = nums.length;
        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(0, 1);

        int prefixsum = 0;
        int count = 0;

        for (int i = 0; i < n; i++) {
            prefixsum += nums[i];

            int a = ((prefixsum % k) + k) % k;

            if (map.containsKey(a)) {
                count += map.get(a);
            }

            map.put(a, map.getOrDefault(a, 0) + 1);
        }

        return count;
    }
}