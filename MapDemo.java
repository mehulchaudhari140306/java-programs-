import java.util.HashMap;
import java.util.Map;

public class MapDemo {
    public static void main(String[] args) {
        HashMap<Integer,String> h=new HashMap<>(Map.of(0,"A",1,"B",3,"C"));
        h.put(4, "D");

           
        
        
        System.out.println(h);

       
        
    }
}
