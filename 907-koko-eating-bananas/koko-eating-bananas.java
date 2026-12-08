
class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int left = 1;
        int right = 0;
        // int ans = -1;

        for (int hr : piles) {
            right = Math.max(hr, right);
        }

        while (left <= right) {
            int k = left + (right - left) / 2;

            if (caneat(piles, h, k)) {
                // ans = k;
                right = k - 1;
            } else {
                left = k + 1;
            }
        }

        return left;
    }

    private boolean caneat(int[] piles, int h, int k) {
        long hours = 0;

        for (int a : piles) {
            hours += (a + k - 1) / k;
        }

        return hours <= h;
    }
}
