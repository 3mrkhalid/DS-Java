
class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class SlinkedList {
    Node head;

    void InsertFirst(int item) {

        Node NewNode = new Node(item);
        NewNode.next = head;
        head = NewNode;
    }

    // Appends or Insert a new node containing the specified item to the end of the linked list.
    void Append(int item) { 

        Node n = new Node(item);

        if(head == null) {
            head = n ;
        }
        else {

            Node temp = head;

            while (temp.next != null) {
                
                temp = temp.next;
            }
            temp.next = n;
        }
    }

    void InsertPosition(int item, int pos) {
        Node newNode = new Node(item);

        if(pos == 0) {
            InsertFirst(item);
            return;
        }

        Node current = head;
        int index = 0;

        // Traverse
        while (current.next != null && index++ < pos - 1) {
            current = current.next;
        }

        if(current.next == null) {
            System.out.println("Position is out of bounds");
            return;
        }

        newNode.next = current.next;
        current.next = newNode;
    }

    void Traverse() {
        Node current = head;

        while (current != null) {
            System.out.print(current.data + "-> ");
            current = current.next;
        }
        System.out.print("Null");
    }

    void Delete(int item) {
        if(head == null) return;

        if(head.data == item) {
            head = head.next;
            return;
        }

        Node temp = head;
        while (temp.next.next != null) {
            
            if(temp.next.data == item) {
                temp.next = temp.next.next;
                return;
            }
            temp = temp.next;
        }

    }

    public void Merge(SlinkedList list2) {

        if (head == null) {
            head = list2.head;
            return;
        }

        Node temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = list2.head;
    }
}

public class Main {
    public static void main(String[] args) {
        SlinkedList sList = new SlinkedList();

        sList.Append(10);
        sList.Append(20);
        sList.Append(30);
        sList.Traverse();
        sList.InsertFirst(2);
        System.out.println("");
        sList.Traverse();

        sList.InsertPosition(10, 3);
        System.err.println("");
        sList.Traverse();
        System.err.println("");
        sList.InsertPosition(10, 10);
        sList.Traverse();
        sList.Delete(20);
        System.out.println("");
        sList.Traverse();


        System.out.println("");

        SlinkedList sList2 = new SlinkedList();
        sList2.Append(10);
        sList2.Append(20);
        sList2.Append(30);
        sList.Merge(sList2);
        sList.Traverse();
    }
}
