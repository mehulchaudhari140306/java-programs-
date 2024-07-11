import java.util.Enumeration;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Iterator;

public class LinkedHashSetDemo {
    public static void main(String[] args) {
        
        HashSet<String> lhs=new HashSet<>(10);
        
        lhs.add("A");
        lhs.add("C");
        lhs.add("E");
        lhs.add("K");
        lhs.add("B");
        lhs.add("G");
        lhs.add("B");
        
        Iterator<String> itr=lhs.iterator();
        
        while(itr.hasNext())
        {
            System.out.println(itr.next());
        }
        
       
        
        Hashtable<Integer,String> ht=new Hashtable<>();
        
        ht.put(1,"A");
        ht.put(2,"B");
        ht.put(3,"C");
        ht.put(4,"D");
        ht.put(5,"E");
        
        
        Enumeration e=ht.elements();
        while(e.hasMoreElements())
        {
            System.out.println(e.nextElement());
        }
        
        ht.computeIfAbsent(7, (k)->"Z"+k);

        System.out.println(ht);
    }   
    
}
