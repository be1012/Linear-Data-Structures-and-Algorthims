package Assingment1;

public class ArrayQueue implements Queue<Object> {
    private Object[] Q;

    private int head;
    private int tail;

    public ArrayQueue(int capacity) {
        // TASK 3.A.a
        Q = new Object[capacity + 1];
        head = 0;
        tail = 0;
    }

    public void enqueue(Object x) {
        // TASK 3.A.b
        if ((tail + 1) % Q.length == head) {
            throw new RuntimeException("Queue is full");
        }
        else{
            Q[tail] = x;
            if (tail == Q.length - 1) {
                tail = 0;
            }
            else{
                tail++;
            }
        }

    }

    public Object dequeue() {
        // TASK 3.A.c
        if (head == tail) {
            throw new RuntimeException("No objects in queue");
        }
        else{
            Object headElm = Q[head];
            Q[head] = null;

            if (head == Q.length - 1) {
                head = 0;
            }
            else{
                head++;
            }
            return headElm;
        }


    }

    public Object next() {
        // TASK 3.A.d
        if (head == tail) {
            throw new RuntimeException("No objects in queue");
        }
        else{
            return Q[head];
        }

    }

    public boolean empty() {
        // TASK 3.A.e
        return head == tail;
    }

    public static void main(String[] args) {
        Queue<Object> test = new ArrayQueue(20);
        System.out.println(test.empty());
        for (int i=0; i<10; i++) {
            test.enqueue(i+100);
        }
        System.out.println(test.empty());
        System.out.println(test.next());
        for (int i=0; i<5; i++) {
            int x = (int)test.dequeue();
            System.out.print(x + " ");
        }
        System.out.println();
        for (int i=0; i<15; i++) {
            test.enqueue(i);
        }
        while (!test.empty()) {
            int x = (int)test.dequeue();
            System.out.print(x + " ");
        }
        System.out.println();
    }
}
