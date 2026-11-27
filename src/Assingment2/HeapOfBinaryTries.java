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
        if (rightChild < heapsize && A[rightChild].compare(A[smallest])) {
            smallest = rightChild;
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
        this.A = A;
        heapsize = A.length;

        for (int i = (heapsize / 2) - 1; i >= 0; i--) {
            heapify(i);
        }
    }

    public BinaryTrie extractMin()
    {
        // TASK 3.A.c
        if (heapsize == 0) {
            System.out.println("Heap is empty");
            return null;
        } else {
            BinaryTrie min = A[0];

            A[0] = A[heapsize - 1];
            heapsize--;
            heapify(0);
            return min;

        }
    }

    public void insert(BinaryTrie x) {
        // TASK 3.A.d
        if (heapsize >= A.length) {
            throw new RuntimeException("Heap full");
        }


        heapsize++;
        int i  = heapsize - 1;

        while ( i > 0 && x.compare(A[(i - 1)/2])) {

            A[i] = A[(i - 1)/2];
            i = (i - 1) / 2;
        }
        A[i] = x;
        }


    public int size()
    {
        return heapsize;
    }
}
