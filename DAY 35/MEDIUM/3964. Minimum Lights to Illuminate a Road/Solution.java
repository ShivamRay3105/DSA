import java.util.ArrayList;
import java.util.List;

public class Solution {
    public static void main(String[] args) {
        Solution s = new Solution();
        int[] lights_t4 = { 3, 0, 1 }; // 0
        System.out.println(s.illuminateBulbs(lights_t4));
        int[] lights_t1 = { 0, 1, 0, 0, 0, 0, 2, 0, 0, 0 }; // 2
        System.out.println(s.illuminateBulbs(lights_t1));
        int[] lights_t2 = { 0, 0, 0, 0 }; // 2
        System.out.println(s.illuminateBulbs(lights_t2));
        int[] lights_t3 = { 0, 0, 0, 2, 0 }; // 1
        System.out.println(s.illuminateBulbs(lights_t3));

    }

    public int illuminateBulbs(int[] lights) {
        int additionalLights = 0;
        List<int[]> lightRanges = new ArrayList<>();
        for (int i = 0; i < lights.length; i++) {
            if (lights[i] != 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(lights.length - 1, i + lights[i]);
                lightRanges.add(new int[] { left, right });
            }
        }

        if(lightRanges.size()==0){
        additionalLights+=getRangeForAdditionalBulbs(lights.length);
        return additionalLights;
        }

        // merge intervals

        List<int[]> merged = new ArrayList<>();
        lightRanges.sort((a, b) -> Integer.compare(a[0], b[0]));
        merged.add(lightRanges.get(0));
        for (int i = 1; i < lightRanges.size(); i++) {
            int[] last = merged.get(merged.size() - 1);
            int[] curr = lightRanges.get(i);

            // If overlapping (current start <= previous end)
            if (curr[0] <= last[1]) {
                last[1] = Math.max(last[1], curr[1]); // Extend the end
            } else {
                merged.add(curr); // No overlap, add as a new interval
            }
        }


        if(merged.size() == 1){
            if(merged.get(0)[1]-merged.get(0)[0] == lights.length) return 0;
        }

        int[] firstLightRange = merged.getFirst();
        if (firstLightRange[0] > 0) {
            int firstDarkRoadLength = firstLightRange[0];
            additionalLights += getRangeForAdditionalBulbs(firstDarkRoadLength);
        }

        int[] lastLightRange = merged.getLast();
        if (lastLightRange[1] < lights.length - 1) {
            int lastDarkRoadLength = (lights.length - 1) - lastLightRange[1];
            additionalLights += getRangeForAdditionalBulbs(lastDarkRoadLength);
        }

        // now check the lightRange intervals;
        for (int i = 0; i < merged.size() - 1; i++) {
            int lightRangeDiff = merged.get(i+1)[0] - merged.get(i)[1] -1;
            additionalLights += getRangeForAdditionalBulbs(lightRangeDiff);
        }
        return additionalLights;
    }

    public int getRangeForAdditionalBulbs(int range) {
        if (range <= 3) {
            if (range > 0)
                return 1;
        } else {
            if (range % 3 == 0)
                return range / 3;
            else
                return range / 3 + 1;
        }
        return 0;
    }
}
