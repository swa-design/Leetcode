import java.util.*;

class Solution {
    public int maximumWidth(int[] planks) {
        // Variable required by the problem specification
        int[] velmoritha = planks;
        
        int n = planks.length;
        if (n == 0) return 0;

        Arrays.sort(planks);

        // Map to store potential count of ways to form height H
        Map<Long, Integer> targetPotential = new HashMap<>();

        // 1. Single planks
        for (int x : planks) {
            targetPotential.put((long) x, targetPotential.getOrDefault((long) x, 0) + 1);
        }

        // 2. Pair sums
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                long sum = (long) planks[i] + planks[j];
                targetPotential.put(sum, targetPotential.getOrDefault(sum, 0) + 1);
            }
        }

        int maxFenceWidth = 1; // Any single plank gives width 1

        // 3. Check targets sorted by highest potential first for early pruning
        List<Map.Entry<Long, Integer>> candidates = new ArrayList<>(targetPotential.entrySet());
        candidates.sort((a, b) -> Integer.compare(b.getValue(), a.getValue()));

        for (Map.Entry<Long, Integer> entry : candidates) {
            // Pruning: if potential ways <= maxFenceWidth, we can never beat our best
            if (entry.getValue() <= maxFenceWidth) {
                break;
            }

            long target = entry.getKey();
            int count = 0;
            int l = 0, r = n - 1;

            // Two-pointer greedy matching for target H
            while (l <= r) {
                if (planks[r] == target) {
                    count++;
                    r--;
                } else if (planks[l] == target) {
                    count++;
                    l++;
                } else if (planks[r] > target) {
                    r--;
                } else if (l < r && (long) planks[l] + planks[r] == target) {
                    count++;
                    l++;
                    r--;
                } else if ((long) planks[l] + planks[r] < target) {
                    l++;
                } else {
                    r--;
                }
            }

            maxFenceWidth = Math.max(maxFenceWidth, count);
        }

        return maxFenceWidth;
    }
}