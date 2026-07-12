package LinkedList;

import java.util.ArrayList;

public class demoCodeWithHarry {
     public static void main(String[] args) {
        ArrayList<Integer> myarraylist = new ArrayList<>();
        ArrayList<Integer> myarraylist2 = new ArrayList<>(5);
        myarraylist2.add(12);
        myarraylist2.add(34);
        myarraylist2.add(32);
        myarraylist2.add(45);
        myarraylist2.add(53);
        myarraylist.add(7);
        myarraylist.add(2);
        myarraylist.add(0, 1);
        myarraylist.addAll(0,myarraylist2);
      /*   System.out.println("your Arraylist is : ");
        for(int i=0; i<myarraylist.size(); i++){
            System.out.println(myarraylist.get(i));
        }
        try{
            myarraylist.clear();
               System.out.println("clear arraylist");
        
    
        }catch(RuntimeException e){
            System.out.println("arraylist not clear.");
        }
         */
        myarraylist.set(2,554);
        System.out.println(myarraylist.contains(3));
        System.out.println(myarraylist.indexOf(5));
            for(int i=0; i<myarraylist.size(); i++){
            System.out.print(myarraylist.get(i));
            System.out.print(", ");
        }
}x
