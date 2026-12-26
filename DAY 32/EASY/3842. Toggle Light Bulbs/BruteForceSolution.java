import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BruteForceSolution {
    public static void main(String[] args) {
        BruteForceSolution s = new BruteForceSolution();
        List<Integer> bulbs = new ArrayList<>();
        bulbs.add(20);
        bulbs.add(10);
        bulbs.add(10);
        System.out.println(s.toggleLightBulbs(bulbs));
    }
        public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> onBulbs = new ArrayList<>();
        Map<Integer,Integer> bulbToggleNo = new HashMap<>();
        for(int i = 0; i < bulbs.size(); i++){
            bulbToggleNo.put(bulbs.get(i),bulbToggleNo.getOrDefault(bulbs.get(i), 0) + 1);
        }
        for(int i = 0; i < bulbs.size(); i++){
            if(bulbToggleNo.get(bulbs.get(i))%2!=0 && !onBulbs.contains(bulbs.get(i))) onBulbs.add(bulbs.get(i));
        }

        Collections.sort(onBulbs);
        return onBulbs;
}

}
