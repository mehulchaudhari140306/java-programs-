/*class Test extends Thread{
    public void run()
    {
        int i=1;
        while(true){
        System.out.println(i+" Hello");
        i++;
        }
    }
}

public class ThreadTest1 {
    public static void main(String args[] ){
        Test t=new Test();
        t.start();
        int i=1;
        while (true) { 
            System.out.println(i+" World");
            i++;  
        }
    }
}*/

/*public class ThreadTest1 extends Thread {
      public void run()
    {
        int i=1;
        while(true){
        System.out.println(i+" Hello");
        i++;
        }
    }
    public static void main(String args[] ){
     
        ThreadTest1 t=new ThreadTest1();
        t.start();

        int i=1;
        while (true) { 
            System.out.println(i+" World");
            i++;  
        }
    }
}*/

/*public class ThreadTest1 implements Runnable {
      public void run()
    {
        int i=1;
        while(true){
        System.out.println(i+" Hello");
        i++;
        }
    }
    public static void main(String args[] ){
     
        ThreadTest1 t=new ThreadTest1();
        Thread th=new Thread(t);
        th.start();
        int i=1;
        while (true) { 
            System.out.println(i+" World");
            i++;  
        }
    }
}*/

class Test implements Runnable{
     public void run()
    {
        int i=1;
        while(true){
        System.out.println(i+" Hello");
        i++;
        }
    }
    
}
public class ThreadTest1  {
      
    public static void main(String args[] ){
     
        Test t=new Test();
        Thread th=new Thread(t);
        th.start();
        int i=1;
        while (true) { 
            System.out.println(i+" World");
            i++;  
        }
    }
}

