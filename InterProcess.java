class MyData{
    int value;
    boolean flag=true;
   synchronized public void set(int v)
    {
        while(flag!=true)
        try{
            wait();
        }
        catch(Exception e){}
        value=v;
        flag=false;
        notify();

    }
    synchronized public int get()
    {
        while(flag!=false)
        try {
            wait();
        } catch (Exception e) {
        }
        int x=0;
        x=value;
        flag=true;
        notify();

        return x;
        
    }
}

class producer extends Thread{
    MyData Data;
    public producer(MyData Data){
        this.Data=Data;
    }
    public void run()
    {
    
        int cnt=1;
        while(true){
            Data.set(cnt);
            System.out.println("Producer "+cnt);
            cnt++;
        }
    }

}

class consumer extends Thread{
    MyData Data;
    public consumer(MyData Data){
        this.Data=Data;
    }
    public void run()
    {
        int value;
        
        while(true){
            value=Data.get();
            System.out.println("consumer "+value);
            
        }
    }

}


public class InterProcess {
    public static void main(String[] args) {
        MyData data=new MyData();
        producer p=new producer(data);
        consumer c=new consumer(data);
        p.start();
        c.start();
        
    }
}
