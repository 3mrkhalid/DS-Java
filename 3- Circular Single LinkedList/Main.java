class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class CircularSingleLinkedList {
    Node tail;

    void Append(int item) {
        Node n = new Node(item);

        if(tail == null) {
            tail = n;
            tail.next = n;
        }else {

            n.next = tail.next;
            tail.next = n;
            tail = n;
        }
    }

    void Traverse() {

        if(tail == null) return;
        
        Node temp = tail.next;

       do {

        System.out.print(temp.data + " -> ");
        temp = temp.next;

       }while(temp != tail.next);

       System.out.println(tail.data);
    }

    void InsertPosition(int item , int pos) {

            Node n = new Node(item);

            if(tail == null ) {
                n.next = tail.next;
                tail.next = n;
                tail = n;
            }else {

                Node temp = tail.next;
                Node prev = tail;
                int index = 0;


                do {
                    if(index == pos) break;
                    prev = temp;
                    temp = temp.next;
                }while(temp != tail.next);

                prev.next = n;
                n.next = temp;

                if(prev == tail) {
                    tail = n;
                }
            }
        }
    

    void Delete(int data, int pos) {

        if(tail == null) {
            System.out.println("Fuck You");
            return;
        }

        Node temp = tail.next;
        Node prev = tail;

        int index = 0;

        do {

            if(index++ == pos) break;
                prev = temp;
                temp = temp.next;

        }while(temp != temp.next);

        if(index != pos) {
            System.out.println("Position Is Not Found");
            return;
        }

        if(temp == prev) {
            tail = null;
        }

        if(temp == tail) {
            tail = prev;
        }

    }
}

public class Main {

}