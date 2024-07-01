import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.io.IOException;
import java.io.InputStreamReader;

// Ensure Student class is correctly defined
class Student {
    int rollno;
    String name;
    String dept;

    // Default constructor
    public Student() {
    }
}

public class PrintStreamDemo {
    public static void main(String[] args) {
        /*try (FileOutputStream fos = new FileOutputStream("C:\\Users\\mehul\\MyJava\\Test.txt");
             PrintStream ps = new PrintStream(fos)) {

            Student s = new Student();
            s.rollno = 10;
            s.name = "John";
            s.dept = "CSE";

            ps.println(s.rollno);
            ps.println(s.name);
            ps.println(s.dept);

        } catch (IOException e) {
            System.out.println("An IOException was caught: " + e.getMessage());*/
        try (FileInputStream fos = new FileInputStream("C:\\Users\\mehul\\MyJava\\Test.txt");)
             {
                BufferedReader br=new BufferedReader(new InputStreamReader(fos));

            Student s = new Student();
            s.rollno =Integer.parseInt(br.readLine());
            s.name =br.readLine();
            s.dept =br.readLine();

            System.out.println("Roll no "+s.rollno);
            System.out.println("Name "+s.name);
            System.out.println("Dept "+s.dept);


            

        } catch (IOException e) {
            System.out.println("An IOException was caught: " + e.getMessage());


        }
    }
}
