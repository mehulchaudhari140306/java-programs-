abstract class shape{
    abstract double perimeter();
    abstract double Area();

}

class Rectangle extends shape{
    public double length,breadth;

    public double perimeter()
    {
        return 2*(length+breadth);

    }

    public double Area()
    {
        return length*breadth;
    }
}

class circle extends shape{
    double radius;
    @Override
    public double perimeter()
    {
        return 2*Math.PI*radius;

    }

    public double Area()
    {
        return Math.PI*radius*radius;
    }


}

public class abstract1 {
    public static void main(String[] args) {
        Rectangle s1=new Rectangle();
        circle s2=new circle();
        s1.length=10;
        s1.breadth=5;
        s2.radius=7;

        System.out.println(s1.Area());
        System.out.println(s2.perimeter());



        
    }
}
