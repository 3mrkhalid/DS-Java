class Stack {
    private int maxSize;
    private int top;
    private int[] StackArray;

     Stack(int size) {
        maxSize = size;
        StackArray = new int[size];
        top = -1;
     }

     boolean isEmpty() {
        return top == -1;
     }

     boolean isFull() {
        return top == maxSize - 1;
     }
     
     void push(int data) { 
        if(!isFull()) {
            StackArray[++top] = data;
            return;
        }
        System.out.println("Stack is OverFlow!");
     }

     int pop() {
        if(isEmpty()) {
            System.out.println("Stack is UnderFlow! ");
            return -1;
        }else {

            int poppedValue = StackArray[top--];
            return poppedValue;
        }
     }

     int top() {

        if(isEmpty()) {
            System.out.println("Stack is empty!");
            return -1;

        } else {
            return StackArray[top];
        }
     }

     void display() {
        if(isEmpty()) {
            System.out.println("Stack is Empty!");
        }else {
            System.out.println("Stack elment is:");

            int count = 0;
            while( count <= top) {
                System.err.println(StackArray[count++]);
            }
        }
     }
}

public class Main {
    public static void main(String[] args) {
        Stack arr = new Stack(5);

        arr.push(10);
        arr.push(20);
        arr.push(30);
        arr.push(40);
        arr.push(50);
        arr.push(10);

        arr.display();
        System.out.println("");
        System.out.println("Top elment is:" + arr.top());
        System.out.println("Top elment is:" + arr.pop());
        System.out.println("");

        arr.display();
    }
}
