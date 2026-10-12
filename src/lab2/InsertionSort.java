package lab2;

import java.util.Random;

public class InsertionSort {
    private int A[];

    public InsertionSort(int n, int min, int max)
    {
        A = new Random(42).ints(n, min, max).toArray();
    }

    public void print()
    {
        for (int i=0; i<A.length; i++)
        {
            System.out.print(A[i] + " ");
        }
        System.out.println();
    }

    public void sort() {
        // Task 3
        for (int i = 1; i < A.length; i++) {
            int k = A[i];
            int j = i - 1; // Comparison Array location to the left

            while ( j >= 0 && A[j] > k) { // Keeps going back until something is smaller
                A[j + 1] =  A[j]; //Copying to the array
                j--;
            }
            A[j + 1] = k;
        }

    }

    public static void main(String[] args) {
        InsertionSort A = new InsertionSort(10, 0, 100);
        A.print();
        A.sort();
        A.print();
    }
}
