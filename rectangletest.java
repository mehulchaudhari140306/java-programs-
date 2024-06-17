class rectangle{
    public double length;
    public double breadth;
    public double Area()
    {
        return length*breadth;
    }
    public double Perimeter()
    {
        return 2*(length+breadth);
    }
    public boolean issquare()
    {
        if(length==breadth)
        return true;
        else
        return false;
    }
}




public class rectangletest {
    public static void main(String[] args) {
        rectangle r1=new rectangle();
        r1.length=10;
        r1.breadth=5;

        System.out.println("Area= "+r1.Area());
        System.out.println("Perimeter= "+r1.Perimeter());
        System.out.println("Is square "+r1.issquare());
    }
}
