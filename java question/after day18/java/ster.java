import java.io.Serializable;
import java.io.*;
import java.io.*;

class person implements Serializable{
    private String name;
    private int age;

    public person(String name,int age){
        this.name = name;
        this.age = age;
    }

    public void displayInfo(){
        System.out.println("name: " + name);
        System.out.println("age: " + age);
            

    }
}



    public class ster {
    public static void main(String[] args) throws IOException{


        person p1 = new person("pam", 22);

        FileOutputStream f = new FileOutputStream("person.ser");
        ObjectOutputStream o = new ObjectOutputStream(f);
        o.writeObject(p1);
        o.close();
        f.close();
        System.out.println("object serialized");


        FileInputStream f1 = new FileInputStream("person.ser");
        ObjectInputStream o1 = new ObjectInputStream(f1);
        person p2 = (person)o1.readObject();
        o1.close();
        f1.close();

        System.out.println("object deserialized");
        p2.displayInfo();

        
    }
}
