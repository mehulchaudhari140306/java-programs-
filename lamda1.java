interface My{
    //public void display(String s);
    public int Add(int x,int y);
}


public class lamda1 {
    public static void main(String[] args) {
        //My m=(s)->{System.out.println(s);};
        //m.display("HEllo");

        /*My m=(a,b)->{System.out.println("Add "+(a+b));};
        m.Add(12, 10);*/

        /*My m=(a,b)->{return a+b;};
        System.out.println(m.Add(12, 10));*/
        
        My m=(a,b)->a+b;
        int r=m.Add(20, 30);
        System.out.println(r);
        
    }
}
