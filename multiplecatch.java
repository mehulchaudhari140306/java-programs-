public class NestedCatch {
    public static void main(String[] args) {
        int A[]={10,20,0,30,40};
        try{
        int c=A[1]/A[2];
       
        System.out.println(c);
        
        }
        catch(ArithmeticException e){
            System.out.println(e);
        }
        try{
            System.out.println(A[6]); 
        }
    
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println(e);
        }
        System.out.println("Byee");
        
    }
}
