package Assingment2;

public class MergeSort {

    private static int[] merge(int[] A1, int[] A2)
    {
        // TASK 2.A.a

        int[] mergedFully = new int[A1.length + A2.length];

        int A1pos = 0;
        int A2pos = 0;
        int merged = 0;

        while (A1pos < A1.length && A2pos < A2.length) {

            if (A1[A1pos] <= A2[A2pos] ) {
                mergedFully[merged] = A1[A1pos];
                A1pos++;
            } else {
                mergedFully[merged] = A2[A2pos];
                A2pos++;
            }
            merged++;
        }

        while (A1pos < A1.length) {
            mergedFully[merged] = A1[A1pos];
            A1pos++;
            merged++;
        }

        while (A2pos < A2.length) {
            mergedFully[merged] = A2[A2pos];
            A2pos++;
            merged++;
        }
        return mergedFully;
    }

    public static int[] mergesort(int[] A)
    {
        // TASK 2.A.b
        if (A.length <= 1){
            return A;
        } else {

            int midde = A.length / 2;
            int[] lHalf = new int[midde];
            int[] rHalf = new int[A.length - midde];

            for (int i = 0; i < lHalf.length; i++) {
                lHalf[i] = A[i];
            }
            for (int i = 0; i < rHalf.length; i++) {
                rHalf[i] = A[i + midde];
            }

            int[] sortLeft = mergesort(lHalf);
            int[] sortRight = mergesort(rHalf);

            return A = merge(sortLeft, sortRight);

        }
    }

    private static void print(int[] A)
    {
        for (int i=0; i<A.length; i++)
        {
            System.out.print(A[i] + ((i<A.length-1)?", ":""));
        }
        System.out.println();
    }

    public static void main(String[] args) {
        print(merge(new int[] {1,3,5,7,9}, new int[] {2,4,6,8}));
        print(mergesort(new int[] {5,2,8,1,3,9,7,4,6} ));
    }

}
