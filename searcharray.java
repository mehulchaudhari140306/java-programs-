
import java.util.Scanner;

public class searcharray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int A[]={2,4,6,5,7,8,9,21,11};
        int key;

        System.out.println("Enter a Key: ");
        key=sc.nextInt();

        for(int i=0;i<A.length;i++)
        {
            if(key==A[i])
            {
                System.out.println("Element Found at: "+i);
                System.exit(0);
            }
        }
        System.out.println("Not found");

    }
    
}
