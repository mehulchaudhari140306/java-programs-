import java.io.*;

class student implements Serializable{
    private  int Rollno;
    private String Name;
    private String Dept;
    private float avg;
    public static int data=10;
    public transient int t;

    public student() {
    }
    public student(int r,String n,String d,float a){
        Rollno=r;
        Name=n;
        Dept=d;
        avg=a;
        data=500;
        t=100;
    }
    @Override
    public String toString(){
        return "\nStudent Details\n"+
                "\nRoll "+Rollno+
                "\nName "+Name+
                "\nAverage "+avg+
                "\nDept "+Dept+
                "\nData "+data+
                "\nTransient "+t+"\n";
    }

    
}
public class ObjectDemo {
   /*  public static void main(String[] args) throws Exception {
        FileOutputStream fos=new FileOutputStream("Student1.txt");
        ObjectOutputStream oos=new ObjectOutputStream(fos);
        
        student s=new student(17,"Mehul","IT",7.97f);

        oos.writeObject(s);
        oos.close();
        fos.close();*/

        public static void main(String[] args) throws Exception {
            FileInputStream fis=new FileInputStream("Student1.txt");
            ObjectInputStream ois=new ObjectInputStream(fis);
            
            student s=(student)ois.readObject();

            System.out.println(s);

            fis.close();
            ois.close();    
    }
}
