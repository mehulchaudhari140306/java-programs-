interface test{
    void meth1();
    void meth2();
    static void meth3(){
        System.out.println("This is meth1 of class test");
    }
}

interface test2 extends test{
    void meth4();
}

class My implements test2{
    public void meth1(){System.out.println("Meth1");}
    public void meth2(){System.out.println("Meth2");}
    public void meth4(){System.out.println("Meth4");}
}




public class Interface1 {
    public static void main(String[] args) {
      My m=new My();
      m.meth2();
      
        
        
        test.meth3();
        
    }
}
