
/**
 * A simple program that calculates and displays
 * the nth term in the Fibonacci sequence using recursion.
 */

public class Main {
    /**
     * The entry point of the program.
     *
     * @param args command-line arguments passed to the program
     */
    public static void main(String[] args) {
        int n = 15;
        int x = fibonacci(15);

        System.out.println("This is me testing the docker container!");
        System.out.println("The " + n + "th term of the fibonacci sequence is " + x + "!!!!" );

    }


    /**
     * Calculates the nth term of the Fibonacci sequence recursively.
     * example.... 0, 1, 1, 2, 3, 5, 8, ...
     *
     * @param n the position in the Fibonacci sequence to calculate
     * @return the Fibonacci number at position n
     */

    public static int fibonacci(int n){
        if (n == 0) return 0;
        if (n == 1) return 1;
        return fibonacci(n - 1) + fibonacci(n - 2);

    }
}
