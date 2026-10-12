package lab2;

public class Factorial {
    private static int factorial(int n) {
        // Task 2
        // equation = n! = n * (n-1)*(n-2) like discrete maths

       int x = 1;
       for (int i = 1; i <= n; i++) { // Easier to explain if going up in increments
           x *= i;
       }
        return x;

    }

    public static void main(String[] args) {
        System.out.println(factorial(5));
    }
}
