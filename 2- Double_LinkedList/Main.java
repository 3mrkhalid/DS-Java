
class Node {

    int data;
    Node next;
    Node prev;

    Node(int data) {
        this.data = data;
        this.next = null;
        this.prev = null;
    }
}

class DoubleLinkedList {
    Node head;

    void InsertFirst(int item) {
    Node n = new Node(item);

        if (head == null) {
            head = n;
            return;
        }

        n.next = head;
        head.prev = n;
        head = n;
    }

    void InsertPosition(int item , int pos) {
        Node n = new Node(item);

        if(pos == 0) {

            n.next = head;
            if(head != null) {
                head.prev = n;
            }
            head = n;
            return;
        }
            Node temp = head;
            int index = 0;

            while (temp.next != null && index++ < pos - 1) {
                temp = temp.next;
            }

            if(temp == null){
                System.out.println("Position is out of bounds");
                return;
            }

            n.next = temp.next;
            n.prev = temp;

            if(temp.next != null) {
                temp.next.prev = n;
            }

            temp.next = n;
    }

    void Append(int item) {
    Node n = new Node(item);

        if(head == null) {
            head = n;
            return;
        }

        Node temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = n;
        n.prev = temp;
    }

    void Traverse() {
        Node temp = head;

        while (temp != null) {
            System.err.print(temp.data + "->");
            temp = temp.next;
        }
        System.out.println("null");
    }


    void TraverseBackward() {

        Node temp = head;

        if( temp == null) return;

        while (temp.next != null) {
            temp = temp.next;
        }

        while (temp != null) {
            System.out.print(temp.data + "->");
            temp = temp.prev;
        }
        System.out.println("null");
    }

    void Delete(int data) {

        if(head == null){
            System.out.println("list is empty. cannot delet.");
            return;
        }

        Node temp = head;

        if(temp.data == data) {
            if(temp.next == null) {
                head = null;
            } else {
                head = temp.next;
                head.prev = null;
            }
        }

        while (temp.data != data) {
            temp = temp.next;

        }
        if(temp == null) {
            System.out.println("Not found");
        }

        if(temp.next != null){
            temp.next.prev = temp.prev;
        }
        temp.prev.next = temp.next;
    }


}

public class Main {
    public static void main(String[] args) {
        
        DoubleLinkedList d1 = new DoubleLinkedList();

        d1.Append(10);
        d1.Append(20);
        d1.Append(30);
        d1.Append(40);
        d1.Append(50);
        
        d1.Traverse();
        d1.TraverseBackward();
    }
}
