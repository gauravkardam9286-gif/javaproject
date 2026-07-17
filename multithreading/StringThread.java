package multithreading;
class MyThr extends Thread{
    public MyThr(String name){
        super(name);
    }
    public void run(){
        int i = 23;
        System.out.println("Thankyou.");
       /* while(true){
            System.out.println("I am a thread.");
        }*/
    }
}
public class StringThread {
    public static void main(String[] args) {
        MyThr t = new MyThr("Gaurav");
        MyThr t2Thr = new MyThr("FZNMD");
        t.start();
        t2.start();
        System.out.println("the id of the thread t "+ t.getId()) ;
        System.out.println("the id of the thread t "+ t2.getId()) ;
        System.out.println("the id of the thread t "+ t.getName()) ;
        System.out.println("the id of the thread t "+ t2.getName()) ;
    }
}
