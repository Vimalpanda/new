import java.io.*;

public class essay {
    public static void main(String[] args) throws IOException {
        

        BufferedWriter b = new BufferedWriter(new FileWriter("essay.txt"));
        b.write("java is a old programming language \n");
        b.write("java is a hard language \n");
        b.write("java is a old programming language \n");
        b.close();

        BufferedReader r = new BufferedReader(new FileReader("essay.txt"));
        String line;
        int lines = 0;
        int words = 0;
        while ((line = r.readLine()) != null){
            lines++;
            words += line.split("").length; 
        }
        r.close();


        BufferedWriter report = new BufferedWriter(new FileWriter("report.txt"));
        report.write("total lines " + lines + "\n");
        report.write("total words " + words + "\n");
        report.close();

        System.out.println("report generated ");
        



    }
}
