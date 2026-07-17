import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.*;
public class info{
    public void searchstudent(Scanner sc){
      //Scanner sc = new Scanner(System.in);
        System.out.println("Enter Studetn Name To Search : ");
        String searchName = sc.nextLine();

        try{
            File myinfo = new File("info.txt");
            Scanner fileReader = new Scanner(myinfo);
            boolean found = false;

            while(fileReader.hasNextLine()){
                String line = fileReader.nextLine();
                if(line.contains(searchName)){
                    System.out.println("Student Found.");
                    System.out.println(line);
                    found = true;
                    break;

                }
            }
                if(!found){
                    System.out.println("Student Not found");
                }
                fileReader.close();
            
            
            }catch(FileNotFoundException e){
                System.out.println("File Not Found");
            }
          //sc.close();
        
    }

    public void addStudent(Scanner sc){
      //Scanner sc = new Scanner(System.in);
        

        while (true) {

            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();

            try {
                FileWriter myinfo = new FileWriter("info.txt", true);
                myinfo.write("Student Name : " + name + "\n");
                myinfo.close();

                System.out.println("Data Successfully Saved.");

            } catch (IOException e) {
                System.out.println("Error: " + e.getMessage());
            }

            System.out.print("Do you want to add another student? (yes/no): ");
            String choice = sc.nextLine();

            if (choice.equalsIgnoreCase("no")) {
                break;
            }
        }

        // sc.close();  // Abhi ise mat close karo
        System.out.println("Program Ended.");
    }

    public void deleteStudent(Scanner sc){
        System.out.println("Enter Student Name To Delete: ");
        String deleteName = sc.nextLine();
        File inputFile = new File("info.txt");
        File tempFile = new File("temp.txt");

        boolean found = false;

        try{
            Scanner fileReader = new Scanner(inputFile);
            FileWriter writer = new FileWriter(tempFile);
            while(fileReader.hasNextLine()){
                String line = fileReader.nextLine();
                if(line.contains(deleteName)){
                    found = true;
                    continue; 
                }
              writer.write(line + "\n");
            }
            fileReader.close();
            writer.close();

            if(found){
                inputFile.delete();
                tempFile.renameTo(inputFile);
                System.out.println("Student Deleted Successfully");
            }else{
                tempFile.delete();
                System.out.println("Student Not Found ");
            }
        }catch(IOException e){
            System.out.println("Error: "+ e.getMessage());
        }
    }

    public void readStudentList(Scanner sc){
        try{
        File myinfo = new File("info.txt");
        Scanner fileReader = new Scanner(myinfo);
        System.out.println("\n====== Student List =======");
        while(fileReader.hasNextLine()){
            String line = fileReader.nextLine();
            System.out.println(line);
        }
        fileReader.close();
    }catch(FileNotFoundException e){
        System.out.println("File Not Found.");
    }
    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        info obj = new info();
        

        while (true) {

            System.out.println("\n========== STUDENT MANAGEMENT SYSTEM ==========");
            System.out.println("1. Add Student");
            System.out.println("2. Search Student");
            System.out.println("3. Delete Student");
            System.out.println("4. Read Student List");
            System.out.println("5. Exit");
            System.out.print("Enter Your Choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // Enter consume karega

            switch (choice) {

                case 1:
                    obj.addStudent(sc);
                    break;

                case 2:
                    obj.searchstudent(sc);
                    break;

                case 3:
                    obj.deleteStudent(sc);
                    break;

                case 4:
                    obj.readStudentList(sc);
                    break;

                case 5:
                    System.out.println("Thank You!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}