
class Solution {
    public int minSpeedOnTime(int[] dist, double hour) {
        int left = 1;
        int right = 10000000;
        int ans = -1;

        while (left <= right) {
            int speed = left + (right - left) / 2;

            if (canreach(dist, hour, speed)) {
                ans = speed;
                right = speed - 1;
            } 
            else {
                left = speed + 1;
            }
        }

        return ans;
    }

    private boolean canreach(int[] dist, double hour, int speed) {
        int n = dist.length;
        double time = 0;

        for (int i = 0; i < n; i++) {
            double t = (double) dist[i] / speed;

            if (i != n - 1) {
                time += Math.ceil(t);
            } 
            else {
                time += t;
            }
        }

        return time <= hour;
    }
}
