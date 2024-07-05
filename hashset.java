import java.util.*;
public class hashset {
    public static void main(String[] args) {
        HashSet<Integer> h=new HashSet<>(20,0.75f);

        h.add(10);
        h.add(20);
        h.add(30);
        h.add(50);
        h.add(10);

        System.out.println(h);

    }
}
