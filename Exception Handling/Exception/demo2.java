package Exception;


public class demo2 {
    public static void main(String[] args) {
/*         int [] array = {1,2,3,4};
        int a = 5;
        int b =0;

        try{
            int c = a/b;
            System.out.println(c);
        for(int i = 0; i<9; i++){
            System.out.println(array[i]);
        }
    }catch(ArrayIndexOutOfBoundsException e){
        System.out.println("index out of bound try to check." + e);

    }catch(ArithmeticException e){
        System.out.println(e.getMessage());
    }
    
    System.out.println("End of the Programe. ");
    } */
          int [] array = {1,2,3,4};
        int a = 5;
        int b =0;

        try{
            int c = a/b;
            System.out.println(c);
        for(int i = 0; i<9; i++){
            System.out.println(array[i]);
        }
    }catch(Exception e){
        System.out.println("Handling Exception.");
    }
    
    System.out.println("End of the Programe. ");
    }
    
    
}
