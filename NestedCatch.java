public class NestedCatch {
    public static void main(String[] args) {
        int A[]={10,20,0,30,40};
        try{
        int c=A[1]/A[0];
        System.out.println(c);
            try{
            System.out.println(A[3]);
                }
            catch(ArrayIndexOutOfBoundsException e)
            {
                System.out.println(e.getMessage());
            }
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        System.out.println("Byee");
        
    }
}
