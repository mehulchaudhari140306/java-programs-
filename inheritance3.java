/*
class rectangle{
    int length;
    int breadth;

    rectangle()
    {
        length=1;
        breadth=1;
    }

    rectangle(int l,int b)
    {
        length=l;
        breadth=b;
    }
    
    public int Area()
    {
        return length*breadth;
    }

}

class cuboid extends rectangle{
    int height;

    public int volume()
    {
        return length*breadth*height;
    }

    cuboid(int l,int b,int h)
    {
        super(l,b);
        height=h;

    }

    cuboid(int h)
    {
        
        height=h;
    }

    cuboid()
    {
        
        height=1;
    }

}


public class inheritance3 {
    public static void main(String[] args) {
        cuboid c=new cuboid(30);

        System.out.println(c.volume());

    
    }
}
*/
package superconstr;

class Parent
{
    Parent()
    {
        System.out.println("Non-Param of parent");
    }
    Parent(int x)
    {
        System.out.println("Param of parent "+x);
    }
}

class Child extends Parent
{
    Child()
    {
        System.out.println("Non-Param of child");
    }
    Child(int y)
    {
        System.out.println("Param of child");
    }
    Child(int x,int y)
    {
        super(x);
        System.out.println("2 param of child "+y);
    }
}

public class inheritance {

    public static void main(String[] args) {
        //Child c=new Child();
        //Child c=new Child(20);
        Child c=new Child(10,20);
    }
    
}
