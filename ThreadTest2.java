

class Mythread extends Thread{
    public Mythread(String name){
        super(name);
        setPriority(MIN_PRIORITY);
    }
    public void run()
    {
        int i=1;
        while (true) { 
            System.out.println(i);
            i++;
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
            
        }
    }

}

public class ThreadTest2 {
    public static void main(String[] args) {
        Mythread t=new Mythread("My Thraed 1");
       
        t.interrupt();
        System.out.println("Name "+t.getName());
        System.out.println("Id "+t.threadId());
        System.out.println("Priority "+t.getPriority());
        t.start();

        System.out.println("State "+t.getState() );
        System.out.println("Is Alive "+t.isAlive());

        
    }
}
