import java.util.*;
public class ListDemo {
    
    public static void main(String[] args) {
        ArrayList<Integer> al1=new ArrayList<>(20);
        ArrayList<Integer> al2=new ArrayList<>(List.of(40,50,60,70,80,90));

        al1.add(20);
        al1.add(0, 30);
        al1.addAll(1,al2);
        al1.addLast(100);
        al1.add(5,30);
       // System.out.println(al1.lastIndexOf(30));
        //System.out.println(al1.isEmpty());

        /*for(int i=0;i<al1.size();i++)
        {
            System.out.println(al1.get(i));
        }

        for(Integer x:al1 )
        System.out.println(x);*/

        /*for(Iterator<Integer> it= al1.iterator(); it.hasNext();)
        {
            java.lang.Integer x = it.next();
            System.out.println(x);
        }*/

          /*al1.forEach((x)->{
            System.out.println(x);
        });
        
        for(Iterator<Integer> it=al1.listIterator();it.hasNext();)
        while(it.hasNext())
        {
            System.out.println(it.next());
        }*/

        al1.set(0, 110);
        


        System.out.println(al1);
        al1.forEach((n)->show(n));


        
    }

    static void show(int n){
        if(n>60)
        System.out.println(n);
    }
}
