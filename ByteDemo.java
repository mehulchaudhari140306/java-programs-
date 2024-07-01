
import java.io.ByteArrayOutputStream;
import java.io.FileOutputStream;

public class ByteDemo {
    public static void main(String[] args) throws Exception{

       /*  byte b[]={'a','b','c','d','e','f','g','h'};

        ByteArrayInputStream bis=new ByteArrayInputStream(b);

        int x;
        while((x=bis.read())!=-1){
            System.out.println((char)x);
        }
        bis.close();*/

        ByteArrayOutputStream bos=new ByteArrayOutputStream(20);
        bos.write('a');
        bos.write('b');
        bos.write('c');
        bos.write('d');
        bos.write('e');

        byte b[]=bos.toByteArray();
        
        for (byte x : b) {
            System.out.println((char)x);
            
        }

        bos.writeTo(new FileOutputStream("Test.txt"));
        bos.close();

        
    }
} 
