
package throw_throws;

public class demo {
    public static int getNumberFromArray(int array[])throws ArrayIndexOutOfBoundsException{
        return array[6];
    }
    public static void main(String[] args) {
           int [] array = {1,2,3,4};
        int a = 5;
        int b =0;
        try{
        getNumberFromArray(array);
        }catch(Exception e){
            System.out.println("Handling Exception");
        }

    
    System.out.println("End of the Programe. ");
    }
    
    }
    

