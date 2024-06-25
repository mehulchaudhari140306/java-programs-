import java.util.*;
public class trycatch{
    public static void main(String[] args) {
        int a,b,c;
        Scanner sc=new Scanner(System.in);
        a=sc.nextInt();
        b=sc.nextInt();


        try{
        c=a/b;
        System.out.println(c);}
        catch(ArithmeticException e){
            System.out.println(e);
        }
        System.out.println("Byee");
    }
    
}