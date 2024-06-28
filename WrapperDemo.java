public class WrapperDemo {
    public static void main(String[] args) {
        Integer i=Integer.valueOf(10);
        Integer a=20;
        Integer n=a.intValue();
        System.out.println(i.equals(a));
        System.out.println(i.hashCode());
        System.out.println(i.compareTo(10));

        Float f=Float.valueOf("234.4");
        System.out.println(f.intValue());

        String s=new String("Mehul");
        System.out.println(s.charAt(2));
        System.out.println(s.concat("Chaudhari"));

        Byte b=Byte.MAX_VALUE;
        System.out.println(b.floatValue());
        System.out.println(b.longValue());

        long l=b.longValue();

        System.out.println(l);







    }
}
