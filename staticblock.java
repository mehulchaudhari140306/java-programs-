class test{
    static{
        System.out.println("Block 3");
    }
    
}



public class staticblock {
     static{
            System.out.println("Block 2");
        }
    public static void main(String[] args){
        test t1=new test();
    System.out.println("main method");
        
       
        
    }
    static{
        System.out.println("Block 1");
    }
    
}
