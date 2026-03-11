import java.util.ArrayList;
import java.util.List;

public class Ques2 {
    public static void PyTriplet(int limit) {
        List<List<Integer>> li = new ArrayList<>();
        for (int i = 1; i <= limit; i++) {
            for (int j = i + 1; j <= limit; j++) {
                int kSquare = (i * i) + (j * j);
                int k = (int) Math.sqrt(kSquare);
                if ((k * k) == kSquare && k <= limit) {
                    List<Integer> l = new ArrayList<>();
                    l.add(i);
                    l.add(j);
                    l.add(k);
                    li.add(l);
                }
            }
        }
        System.out.println(li);
    }

    public static void main(String args[]) {
        PyTriplet(20);
    }
}
