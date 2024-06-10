public class sumarray {
    public static void main(String[] args) {
        int A[]={2,5,6,7,8,4,11,21};
        int sum=0;

        for(int i=0;i<A.length;i++)  
        {
            System.out.print(A[i]+",");
            sum=sum+A[i];
    
        }
        System.out.println("\nSum of Elements is: "+sum);

    }
}
