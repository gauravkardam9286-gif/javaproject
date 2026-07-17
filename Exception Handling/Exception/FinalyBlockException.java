package Exception;
public class FinalyBlockException{
    public static void main(String[] args) {
        int [] array = new int[5];
        System.out.println("Hello World");
        try{
        System.out.println(array[8]);
        }catch(Exception e){
            System.out.println("Exception Handling");
        }finally{
            System.out.println("I Will Run Always.");
        }
        System.out.println("by gys. ");
    }
}