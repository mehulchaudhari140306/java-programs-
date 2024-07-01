
import java.io.*;
public class FileRead {
    /**
     * @author mehul
     * @param args
     * @throws Exception
     */
    public static void main(String[] args) throws Exception{
        try(FileInputStream fis=new FileInputStream("Test.txt");)
        {
            /*byte b[]=new byte[fis.available()];
            fis.read(b);
            String str=new String(b);

            System.out.println(str);

            int x;

            do { 
                x=fis.read();
                if(x!=-1)
                System.out.print((char)x);

            } while (x!=-1);*/

            int x;

            while((x=fis.read())!=-1){
                System.out.print((char)x);

            }

        }
        
    }
}
