class MyCode{
    public String toString(){
        return "mehul";

    }

    public int hashCode(){
        return 123456789;
    }

    
    
}

public class LangDemo {
    public static void main(String args[]){
        Object o1=new Object();
        Object o2=o1;
        o1.hashCode();
        System.out.println(o1.hashCode()+" "+o2.hashCode());
        System.out.println(o1.equals(o2));
        MyCode m=new MyCode();
        System.out.println(m.hashCode());
        System.out.println(o1.equals(m));

        
        

    }
}
