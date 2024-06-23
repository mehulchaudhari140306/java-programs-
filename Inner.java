class outer{
    int x=10;
    inner i=new inner();
    class inner{
        void innerdisplay()
        {
            class abc{
                void print()
                {
                    System.out.println("abc");
                }
                abc a=new abc();
                
            }
            System.out.println("Inner Hello");
        }
    }

    void outerdisplay()
    {
        System.out.println("Outer Hello");
        i.innerdisplay();
    }


}



public class Inner {
    public static void main(String[] args) {
        outer o=new outer();

        o.outerdisplay();
        
        outer.inner oi=new outer().new inner();
        oi.innerdisplay();

        

        
    }
}
