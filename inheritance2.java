class Parent{
    public Parent()
    {
        System.out.println("Parent class");
    }
}

class child extends Parent{
    public child()
    {
        System.out.println("Child class");
    }

}

class Grandchild extends child{
    public Grandchild()
    {
        System.out.println("Grandchild class");
    }
}


public class inheritance2 {
    public static void main(String[] args) {
        Grandchild p=new Grandchild();
    }
}
