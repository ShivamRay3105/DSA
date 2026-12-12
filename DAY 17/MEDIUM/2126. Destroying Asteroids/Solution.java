import java.util.Arrays;

class Solution {
    public boolean asteroidsDestroyed(int mass, int[] asteroids) {
        Arrays.sort(asteroids);
        long masss = mass;
        for (long asteroid : asteroids) {
            if (masss >= asteroid)
                masss += asteroid;
            else
                return false;
        }
        return true;
    }
}