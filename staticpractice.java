class test{
    static int y=10;
    int z=20;
     void display(){
        System.out.println(y+" "+z);
        test.show();
    }
    static void show(){
        System.out.println(y);
    }

}


public class staticpractice {
    public static void main(String[] args){
        test t1=new test();
        test t2=new test();
        t1.z=30;
        t1.y=20;
        t1.display();
        
        System.out.println(t1.y);
        System.out.println(t2.y);
        
    }
}
