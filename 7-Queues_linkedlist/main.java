//First in Last out
class Node {

    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class LinkedQueue {

    Node front, rear;

    LinkedQueue(){this.front = this.rear = null;}

    boolean isEmpty() {return (front == null);}

    void Enqueue(int data) {

        Node n = new Node(data);

        if(rear == null) {
             front = rear = n;
             System.out.println(data + "enqueue to queue");
             return;
        }
        rear.next = n;
        rear = n;
        System.out.println(data + "enqueue to queue");
    }

    int Dequeue() {
        if(isEmpty()) {System.out.println("Queue is Empty, Cann't dequeue."); return -1;}

        int DValue = front.data;

        front = front.next;

        if(front == null) rear = null;

        return DValue;
    }

    void Display() {

        Node temp = front;

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }

}

public class main {
    public static void main(String[] args) {

        LinkedQueue q = new LinkedQueue();
        System.out.println("Is queue empty? " + q.isEmpty());

        q.Enqueue(10);
        q.Enqueue(20);
        q.Enqueue(20);
        q.Enqueue(30);
        q.Enqueue(40);

        q.Display();

        System.out.println("Is queue empty? " + q.isEmpty());

        q.Dequeue();

        q.Display();


    }
}
