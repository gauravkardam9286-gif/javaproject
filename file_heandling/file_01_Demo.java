import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
public class file_01_Demo{
    public static void main(String[] args) {

        // code to create new file
       
       /* File myfile = new File("01word.txt");
        try{
            myfile.createNewFile();
        }catch(IOException e){
            System.out.println("Enable to create this file.");
            e.printStackTrace();        
        }
            
        

        // code to write to a file

        try {
        FileWriter fileWriter = new FileWriter("01word.txt");
             fileWriter.write("this is our first file in our java course.\n okay now by");
            fileWriter.close();
           
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        x

        // Readind a file

        File myfile = new File("02word.txt");
        try {
             Scanner sc = new Scanner(myfile);
             while(sc.hasNextLine()){
                String line = sc.nextLine();
                System.out.println(line);
             }
             sc.close();
        } catch (FileNotFoundException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

        */

        File myfile = new File("02word.txt");
        if(myfile.delete()){
            System.out.println("I hava deleted: "+ myfile.getName());
        }else{
            System.out.println("Some Problem Occured while deleting the file.");
        }
    }
}