package Assingment1;

public class DoubleLinkedList implements List<Object> {
    private class ListNode {
        public ListNode(Object x) {
            key = x;
        }
        public Object key;
        public ListNode prev = null;
        public ListNode next = null;
    }

        ListNode head;
        ListNode tail;

    public DoubleLinkedList()
    {
        // TASK 1.A
        head = null;
        tail = null;
    }

    public void prepend(Object x) {
        // TASK 1.B
        ListNode newNode = new ListNode(x);

        if (head != null){
            newNode.next = head;
            head.prev = newNode;
        }
        else {
            tail = newNode;
        }
        head = newNode;
    }

    public Object getFirst() {
        // TASK 1.C
        if (head == null) {
            throw new RuntimeException("List is empty");
        }
        return head.key;
    }

    public void deleteFirst() {
        // TASK 1.D
        if (head == null) {
            throw new RuntimeException("List is empty");
        }

        head = head.next;

        if (head != null) {
            head.prev = null;
        }
        else {
            tail = null;
        }

    }

    public void append(Object x) {
        // TASK 1.E
        ListNode newNode = new ListNode(x);

        if (tail != null) {
            tail.next = newNode;
            newNode.prev = tail;
        }
        else {
            head = newNode;
        }
        tail = newNode;
    }

    public Object getLast() {
        // TASK 1.F
        if (tail != null){
            return tail.key;
        }
        else {
            throw new RuntimeException("List is empty");
        }
    }

    public void deleteLast() {
        // TASK 1.G
        if (tail == null) {
            throw new RuntimeException("List is empty");
        }
        tail = tail.prev;

        if (tail != null) {
            tail.next = null;
        }
        else {
            head = null;
        }
    }

    public boolean empty() {
        // TASK 1.H
        if (head == null && tail == null) {
            return true;
        } else {
            return false;
        }
    }

    public static void main(String[] args) {
        List<Object> test = new DoubleLinkedList();
        System.out.println(test.empty());
        for (int i=0; i<10; i++) {
            test.prepend(i + 100);
        }
        System.out.println(test.empty());
        for (int i=0; i<5; i++) {
            int x = (int)test.getFirst();
            System.out.print(x + " ");
            test.deleteFirst();
        }
        System.out.println();
        for (int i=0; i<10; i++) {
            test.append(i + 200);
        }
        while (!test.empty()) {
            int x = (int)test.getLast();
            System.out.print(x + " ");
            test.deleteLast();
        }
    }
}
