import java.util.*;

class point implements Comparable{
    int x,y;
    public point(int x,int y){
        this.x=x;
        this.y=y;
    }

    public String toString(){
        return "x= "+x+" y= "+y;

    }

  

    @Override
    public int compareTo(Object o) {
        point p=(point)o;
        if(this.x<p.x)
            return -1;
        else if(this.x>p.x)
            return 1;
        else
        {
        if(this.y<p.y) 
            return -1;
        else if(this.y>p.y)
            return 1;
        else 
            return 0;
        }
    }


}

public class SetDemo1 {
    public static void main(String[] args) {

        TreeSet<point> t=new TreeSet<>();
        t.add(new point(1,1));
        t.add(new point(5,5));
        t.add(new point(5,2));

        System.out.println(t);

        
    }
}
