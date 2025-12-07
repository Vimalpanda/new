import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class merge {
    public static void main(String[] args) throws IOException{
        

        BufferedReader b1 = new BufferedReader(new FileReader("C:\\Users\\KIIT\\OneDrive\\Desktop\\java\\file1.txt"));
        BufferedReader b2 = new BufferedReader(new FileReader("C:\\Users\\KIIT\\OneDrive\\Desktop\\java\\file2.txt"));
        BufferedWriter m = new BufferedWriter(new FileWriter("C:\\Users\\KIIT\\OneDrive\\Desktop\\java\\merged.txt"));

        String l1 = b1.readLine();
        String l2 = b2.readLine();
        
        while(l1 != null || l2 != null ){
            if (l1 != null){
                m.write(l1);
                m.newLine();
                l1 = b1.readLine();
            }
            if (l2 != null){
                m.write(l2);
                m.newLine();
                l2 = b2.readLine();
            }
        }
        b1.close();
        b2.close();
        m.close();
        System.out.println("merge completed");


    }
}
