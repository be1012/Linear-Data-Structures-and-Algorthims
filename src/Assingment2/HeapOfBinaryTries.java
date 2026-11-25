package Assingment2;

public class HeapOfBinaryTries {
    private BinaryTrie[] A;
    private int heapsize;

    private void heapify(int i) {
        // TASK 3.A.a

        int smallest = i;
        int leftChild = 2 * i + 1;
        int rightChild = 2 * i + 2;

        if (leftChild < heapsize && A[leftChild].compare(A[smallest])) {
            smallest = leftChild;
        }

        if (smallest != i) {
            BinaryTrie tmp = A[i];
            A[i] = A[smallest];
            A[smallest] = tmp;

            heapify(smallest);
        }
    }

    public HeapOfBinaryTries(BinaryTrie[] A)
    {
        // TASK 3.A.b
        throw new RuntimeException("Not yet implemented!");
    }

    public BinaryTrie extractMin()
    {
        // TASK 3.A.c
        throw new RuntimeException("Not yet implemented!");
    }

    public void insert(BinaryTrie x) {
        // TASK 3.A.d
        throw new RuntimeException("Not yet implemented!");
    }

    public int size()
    {
        return heapsize;
    }
}
