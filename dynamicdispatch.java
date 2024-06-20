class sup{
    public void meth1()
    {
        System.out.println("Super meth 1");
    }
    public void meth2()
    {
        System.out.println("Super meth 2");
    }
    

}

class sub extends sup{
    public void meth2()
    {
        System.out.println("Sub meth 2");
    }
    public void meth3()
    {
        System.out.println("Sub meth 3");
    }


}


public class dynamicdispatch {
    public static void main(String[] args) {
        sub s=new sub();
        s.meth1();
      
        s.meth3();
        s.meth2();
        
    }
}
