class superclass{
public void display()
{
    System.out.println("HEllo");
}


}

class sub extends superclass{
    public void display()
    {
        System.out.println("HEllo World");
    }
}

public class override {
    public static void main(String[] args) {
        superclass s=new superclass();

        s.display();

        sub s2=new sub();

        s2.display();


        
    }
}
