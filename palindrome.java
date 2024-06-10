
import java.util.Scanner;

public class palindrome {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n=sc.nextInt();
        int m=n;
        int rev=0,rem=0;
        while(n>0)
        {
            rem=n%10;
            rev=rev*10+rem;
            n=n/10;
    
        }
     
        if(rev==m){
            System.out.println("Its a palindrome number");
        }
        else
        {
            System.out.println("Its not a palindrome number");
        }
    }
}
