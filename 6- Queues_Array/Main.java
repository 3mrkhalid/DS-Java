
class ArrayQueue {

    private int[] queue;
    private int front;
    private int rear;
    private int size;

    ArrayQueue(int size) {

        this.size = size;
        queue = new int[size];
        front = -1;
        rear = -1;
    }

    boolean isFull() {
        return rear == size - 1;
    }

    boolean isEmpty() {
        return front == -1 || front > rear;
    }

    void Enqueue(int value) {
        if(isFull()) {
            System.out.println("Queue OverFlow - Cann't Insert");
            return;
        }
        if(front == -1) front = 0; // Front Insertion
        queue [++rear] = value;
        System.out.println("Enqueued: " + value);
    }

    int Dequeue() {
        if(isEmpty()) {
            System.out.println("Queue UnderFlow - Nothing dequeue");
            return -1;
        }

        int removed = queue[front++];
        System.out.println("Dequeue: "+ removed);
        return removed;
    }

    int peek() {

        if(isEmpty()) {
            System.out.println("Queue Is Empty - Nothing to Peek");
            return -1;
        }

        return queue[front];
    }

    void display() {
        if(isEmpty()) {
            System.out.println("Queue is Empty");
            return;
        }
        System.out.println("Queue Elements");

        for(int i = front ; i < rear ; i++){
            System.out.print(queue[i] + " ");
        }
        System.out.println();
    }
}
public class Main {
    public static void main(String[] args ) {
        
        ArrayQueue q = new ArrayQueue(5);

        q.Enqueue(5);
        q.Enqueue(10);
        q.Enqueue(15);
        q.Enqueue(20);
        q.display();
        q.Dequeue();
        q.display();

        System.out.println("Front Elmenet is : " + q.peek());
    }
}

