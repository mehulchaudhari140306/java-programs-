import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class FileExample{
    public static void main(String[] args) {
        try{
            FileOutputStream fos=new FileOutputStream("Test.txt");
            String str="Mehul Bharat Chaudhari";
            //fos.write(str.getBytes());

            byte b[]=str.getBytes();
            //fos.write(b);

            //fos.write(b, 0, 5);

            for(byte x:b){
                fos.write(x);

            }

            fos.close();


        }
        catch(FileNotFoundException e){
            System.out.println(e);
        }
        catch(IOException e){
            System.out.println(e);
        }
        
    }
}