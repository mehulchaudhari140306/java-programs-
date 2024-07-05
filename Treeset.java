
import java.util.List;
import java.util.TreeSet;

public class Treeset {
    public static void main(String[] args) {
        TreeSet<Integer> t=new TreeSet<>(List.of(50,60,70,80,90,100));

        t.add(10);
        t.add(30);
        t.add(20);
        t.add(40);
        t.add(5);

        System.out.println(t.ceiling(21));//to show nearest greatest element
        System.out.println(t.clone());

        System.out.println(t);
    }
}
