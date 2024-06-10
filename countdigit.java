import java.util.Scanner;

public class countdigit {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n,cnt=0;
        System.out.println("enter a number: ");
        n=sc.nextInt();
        while(n>0)
        {
            n=n/10;
            cnt++;
        }
        System.out.println("The no. of digits is: "+cnt);

    }
}
