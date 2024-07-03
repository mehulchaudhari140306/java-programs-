
import java.io.*;


class Customer implements Serializable{
    String CustId;
    String name;
    String phno;
    static int cnt=0;

    public Customer(){

    }

    public Customer(String n,String p){
        CustId="C"+cnt;
        cnt++;
        name=n;
        phno=p;

    }

    @Override
    public String toString(){
        return "Customer Id : "+CustId+"\nName: "+name+"\nPhone no: "+phno;

        
    }  
}

public class SCIO3 {
    /*public static void main(String[] args) throws Exception {
        Customer list[]={new Customer("John","7942345765"),new Customer("Smith","6532187456"),
        new Customer("Adam","3456784592"),new Customer("Sam","9987654345")};

        FileOutputStream fos=new FileOutputStream("Customer.txt");
        ObjectOutputStream oos=new ObjectOutputStream(fos);

        oos.writeInt(list.length);

        

        for(Customer c:list)
        {
            oos.writeObject(c);
        }

        oos.close();
        fos.close();*/

        public static void main(String[] args) throws Exception {

            java.util.Scanner sc=new java.util.Scanner(System.in);
            
            FileInputStream fis=new FileInputStream("Customer.txt");
            ObjectInputStream ois=new ObjectInputStream(fis);

            int length=ois.readInt();

            Customer list[]=new Customer[length];
             for(int i=0;i<length;i++){
                list[i]=(Customer) ois.readObject();
             } 

             System.out.println("Enter the name of Customer: ");
             String name=sc.nextLine();

             for(int i=0;i<length;i++){
                if(name.equalsIgnoreCase(list[i].name))
                System.out.println(list[i]);

             }
            ois.close();
            fis.close();
        
    }
}
