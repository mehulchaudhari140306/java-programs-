public class WrapperDemo2 {
    public static void main(String[] args) {
        int m=10;
        Integer a=m;
        Integer b=20;
        System.out.println(a.valueOf("1234", 8));
        System.out.println(a.decode("0234"));

        System.out.println(b.reverse(127));

        System.out.println(Integer.parseInt("123"));
        System.out.println(Integer.reverseBytes(128)==Integer.MIN_VALUE);
        System.out.println(Integer.toBinaryString(40));
        

    }
}
