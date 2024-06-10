
import java.util.Scanner;

public class armstrong {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number ");
        int n=sc.nextInt();
        int m=n;
        int r;
        int sum=0;
        while(n>0)
        {
            r=n%10;
            sum=sum+r*r*r;
            n=n/10;
        }
        if(sum==m)
        System.out.println("It is an Armstrong number: ");
        else
        System.out.println("It is not  an Armstrong number: ");
    }

}
