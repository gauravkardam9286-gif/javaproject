class Node{
    int data;
    Node next;

    Node(int data){
        this.data = data;
        this.next = null;



    }
    
}
public class LinkedlistPrint{
    Node head;

    // print linked list
    public void printlist(){
        Node temp = head;
        while(temp != null){
            System.out.println(temp.data +" -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

}



public static void main(String args[]){
    LinkedlistPrint list = new LinkedlistPrint();
    list.head = new Node(10);


}
    

