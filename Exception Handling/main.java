class NegativeRadiusException extends Exception{
    @Override
    public String toString(){
        return "radius cannot be negative.";
    }

    @Override
    public String getMessage(){
        return "radius cannot be negative.";
    }
}
public class main {
public static int divide(int a, int b)throws ArithmeticException{
   // made by gaurav
   
    int result =  a/b;
   return result;
}

public static double area(int r) throws NegativeRadiusException{
    if(r<0){
        throw new NegativeRadiusException();
    }
    double result = Math.PI * r *r;
    return result;
}
public static void main(String args[]){
    // made by you
    try{
    int c = divide(5, 0);
    System.out.println("result : " + c);

    double ar = area(4);
    System.out.println(ar);
}catch(Exception e){
    System.out.println("Exception");
}
}
} 