
import java.io.RandomAccessFile;

public class RandomAccessDemo {
    public static void main(String[] args) throws Exception{
        RandomAccessFile rf=new RandomAccessFile("Test.txt","rw");
        System.out.println((char)rf.read());
        System.out.println((char)rf.read());
        System.out.println((char)rf.read());
        rf.write('u');
        System.out.println((char)rf.read());
        System.out.println((char)rf.read());
        System.out.println((char)rf.read());
        rf.seek(11);
        System.out.println((char)rf.read());
        System.out.println((char)rf.read());
        rf.seek(rf.getFilePointer()+2);
        System.out.println((char)rf.read());
        System.out.println((char)rf.read());
        


        
    }
}
