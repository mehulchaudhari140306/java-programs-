import java.util.*;
public class factorial {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        long fact=1;
        int n,i;
        System.out.println("Enter a Number: ");
        n=sc.nextInt();
        for(i=1;i<=n;i++)
        {
            fact=fact*i;
        }
        System.out.println(n+"!="+fact);
    }
}
