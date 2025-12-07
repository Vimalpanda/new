import java.io.*;
public class nain {
    public static void main(String[] args) throws IOException{
        // try{
            // File f = new File("C:\\Users\\KIIT\\OneDrive\\Desktop\\ample.txt");
            // f.createNewFile();
            // // FileWriter fw = new FileWriter(f);
            // BufferedWriter fw = new BufferedWriter(new FileWriter(f));
            // fw.write("this is a simple file example for file handling");
            // fw.close();
            // System.out.println("file written");

            // FileReader fr = new FileReader(f);
            // int ch;
            // System.out.println("file content");
            // while ((ch = fr.read()) != -1){
            //     System.out.println((char)ch);
            // }
            // fr.close();
            
    // } catch (IOException e){
    //     System.out.println("error occured");
    // }


    File f = new File("C:\\Users\\KIIT\\OneDrive\\Desktop\\ample.txt");
    File newf = new File("C:\\Users\\java\\chicken.txt");
    f.renameTo(newf);

    Files.copy(Path.of("C:\\Users\\java\\chicken.txt"),Path.of("C:\\Users\\java\\chicken.txt"));



}
}