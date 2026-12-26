import java.util.ArrayList;
import java.util.List;

public class OptimizedSolution {
     public static void main(String[] args) {
        BruteForceSolution s = new BruteForceSolution();
        List<Integer> bulbs = new ArrayList<>();
        bulbs.add(10);
        bulbs.add(10);
        bulbs.add(10);
        System.out.println(s.toggleLightBulbs(bulbs));
    }
    public List<Integer> toggleLightBulbs(List<Integer> bulbs){
        List<Integer> onBulbs = new ArrayList<>();
        boolean[] toggleBulbs = new boolean[102];
        for(int i = 0; i < bulbs.size(); i++){
            Integer bulb = bulbs.get(i);
            toggleBulbs[bulb] = !toggleBulbs[bulb];
        }
        for(int i = 0; i < 100; i++){
            if(toggleBulbs[i]) onBulbs.add(i);
        }
        return onBulbs;
    }
}
