class car{
    public void start(){
        System.out.println("The car is started");
    }

    public void Accelerate()
    {
        System.out.println("The Car is Accelerated");
    }

    public void Changegear()
    {
        System.out.println("The car gear is changed");
    }
}

class luxurycar extends car{
    @Override
    public void Changegear()
    {
        System.out.println("Automatic gear");

    }

    public void roof()
    {
        System.out.println("The roof is open");
    }
}

public class practiceoverride2{
    public static void main(String[] args) {
        car l=new luxurycar();
        l.start();
        l.Changegear();
        


        
    }

}