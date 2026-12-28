class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v == 0) continue;
            int left = Math.max(0, i - v);
            int right = Math.min(n - 1, i + v);
            diff[left]++;
            diff[right + 1]--;
        }

        boolean[] lit = new boolean[n];
        int active = 0;
        for (int i = 0; i < n; i++) {
            active += diff[i];
            lit[i] = active > 0;
        }

        // Greedy coverage: whenever i is unlit, place a light covering [i, i + 2 * radius]
        // (Adjust `radius` to match the problem's exact light-power definition if it's fixed vs index-based)
        int count = 0;
        int i = 0;
        while (i < n) {
            if (lit[i]) {
                i++;
                continue;
            }
            count++;
            // If each added light has radius 1 -> covers up to i + 2, so next is i + 3
            // If you want the exact radius from the problem statement, plug it in here:
            int coveredUntil = Math.min(n - 1, i + 2);
            i = coveredUntil + 1;
        }
        return count;
    }
}