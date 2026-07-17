  import java.util.ArrayList;
  import java.util.Scanner;

public class arraylistEmployee {

  
    public static void main(String[] args) {
        ArrayList<String> employename = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Employee Name: ");
        while(true){
            System.out.println("=================================");
            System.out.println("     EMPLOYEE MANAGEMENT SYSTEM");
            System.out.println("=================================");
            System.out.println("1. Add Employee");
            System.out.println("2. Update Employee Name");
            System.out.println("3. Find Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Delete All Employees");
            System.out.println("6. Display All Employees");
            System.out.println("7. Exit");
            System.out.println("=================================");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice){
                case 1:
                    System.out.print("Eneter The Name: ");
                    String name = sc.nextLine();
                    employename.add(name);
                    System.out.println("Employee Added Succesfully.");
                    break;
                case 2:

                    System.out.print("Enter Index Of Employee: ");
                    int n = sc.nextInt();
                    sc.nextLine();
                    if((n)>=0 && n< (employename.size()+1)){
                          System.out.print("Enter Name To Update: ");
                    String Update = sc.nextLine();
                    employename.set((n), Update);
                      System.out.println("Update Succesfully.");
                    break;

                    }else{
                        System.out.println("Invalid Index.");
                        break;
                    }
                    
                  
                  
                case 3:
                    System.out.print("Enter Name To Find: ");
                    String search = sc.nextLine();
                    boolean found = false;
                    for(int i = 0; i<employename.size(); i++){
                        if(employename.get(i).equals(search) ){
                            System.out.println("Employee Found.");
                            System.out.println((i+1)+". "+employename.get(i));
                            found = true;
                            break;
                        }
                    }
                    if(!found){
                    System.out.println("Employe Not Exit.");
                    }
                    
                    break;
                case 4:
                    System.out.print("Enter Employe Name To Delete: ");
                    String delete = sc.nextLine();
                    employename.remove(delete);
                    System.out.println("Employe Delete Succesfully.");
                    break;
                case 5:
                    System.out.println("Deleting Process Start... ");
                    employename.clear();
                    System.out.println("All Employe Delete Succesfully.");
                    break;
                case 6:
                    System.out.println("Display All Employees");
                    for(int i = 0; i< employename.size(); i++){
                        System.out.println((i+1)+". "+employename.get(i));
                    }
                    System.out.println("Display Succesully.");
                    break;
                case 7:
                System.out.println("Programe Ended...");
                System.exit(0);
                default:

                    System.out.println("Invalid Choice.");
                    break;
               }
               
        }

    }
    
}
