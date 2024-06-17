 class circle{
    public double radius;
    public double Area()
    {
        return Math.PI*radius*radius;
    }
    public double Circumference()
    {
        return 2*Math.PI*radius;
    }
    public double Perimeter()
    {
        return Circumference();
    }

}


public class scoop1{
    public static void main(String[] args) {
        circle c1=new circle();
        circle c2=new circle();
        c1.radius=7;
        c2.radius=1;

        System.out.println("Area= "+c1.Area());
        System.out.println("Circumference= "+c1.Circumference());
        System.out.println("Perimeter= "+c1.Perimeter());

        System.out.println("Area2= "+c2.Area());
        System.out.println("Circumference2= "+c2.Circumference());
        System.out.println("Perimeter2= "+c2.Perimeter());


    }
}