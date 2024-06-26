 class LowbalanceException extends Exception{
    public String toString()
    {
        return "Balance Should not be less than 5000";
    }


}
public class checkedunchecked {
    
    static void fun2(){
        try {
            throw new LowbalanceException();
        } catch (Exception e) {
            System.out.println(e);

        }
    }
    static void fun1(){
        fun2();
    }
    public static void main(String[] args) {
        fun1();
    }
}
