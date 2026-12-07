
class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
        int n = bloomDay.length;

        if (m * k > n) {
            return -1;
        }

        int left = Integer.MAX_VALUE;
        int right = Integer.MIN_VALUE;

        for (int bloom : bloomDay) {
            left = Math.min(bloom, left);
            right = Math.max(bloom, right);
        }

        int ans = -1;

        while (left <= right) {
            int days = left + (right - left) / 2;

            if (canmake(bloomDay, m, k, days)) {
                ans = days;
                right = days - 1;
            } else {
                left = days + 1;
            }
        }

        return ans;
    }

    private boolean canmake(int[] bloomDay, int m, int k, int days) {
        int count = 0;
        int b = 0;

        for (int day : bloomDay) {
            if (day <= days) {
                count++;

                if (count == k) {
                    b++;
                    count = 0;
                }
            } else {
                count = 0;
            }
        }

        return b >= m;
    }
}
