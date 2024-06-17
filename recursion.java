public class recursion {
    static void number(int n)
    {
        if(n>0)
        {
            System.out.println(n);
            number(n-1);
        }
    }
    public static void main(String[] args) {
        number(3);
    }
}
