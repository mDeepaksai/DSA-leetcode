
class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int left = 0;
        int right = 0;
        int ans = -1;

        for (int w : weights) {
            left = Math.max(left, w);
            right += w;
        }

        while (left <= right) {
            int cap = left + (right - left) / 2;

            if (canship(weights, days, cap)) {
                ans = cap;
                right = cap - 1;
            } else {
                left = cap + 1;
            }
        }

        return ans;
    }

    private boolean canship(int[] weights, int days, int cap) {
        int sum = 0;
        int day = 1;

        for (int i : weights) {
            sum += i;

            if (sum > cap) {
                day++;
                sum = i;
            }
        }

        return day <= days;
    }
}
