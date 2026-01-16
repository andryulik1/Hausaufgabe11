package h1;

public class Node {

    //private int value;
    private Node next;









    public Node(Node next) {
       // this.value = value; //!!!!
        this.next = next;
    }


//    public void setValue(int value) {
//        this.value = value;
//    }
//
//    public int getValue() {
//        return value;
//    }


    public void setNext(Node next) {
        this.next = next;
    }

    public Node getNext() {
        return next;
    }
}
