package Assingment2;

public class DivideAndConquer {

    public static int fibonacci(int n) {
        // TASK 1.A.a

        if (n == 0)
            return 0;
        else if (n == 1)
            return 1;
        else
            return fibonacci(n-1) + fibonacci(n-2);
    }

    public static int search(int[] A, int v)
    {
        int start = 0;
        int end = A.length-1;

        while (start <= end) {
            int mid = (start + end )/2;

            if (A[mid] == v)
                return mid;
            else if (A[mid] > v) {
                end = mid - 1;
            }
            else{
                start = mid+1;
                }
            }
        return -1;
    }

    public static void hanoi(int n, char A, char B, char C)
    { //Not working :<
        //A starting rod, B is helper rod and C is finshed rod
        // Only returning printing
        // TASK 1.A.c think towers
        if (n == 1){
            System.out.println("Disc " + n + " moved from " + A + " => " + C);

          }
        else {
            hanoi(n-1, A, C, B );

            System.out.println("Disc " + n + " moved from " + A + " => " + C);
            hanoi(n-1, B, A, C);
        }



    }

    public static void main(String[] args) {
        for (int i=0; i<10; i++) {
            System.out.println(fibonacci(i));
        }
        System.out.println();
        for (int i=0; i<10; i++) {
            System.out.println(search(new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9}, i));
        }
        System.out.println();
        hanoi(4, 'A', 'B', 'C');
    }
}
