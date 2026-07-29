import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Main {

    private static final Logger logger = LogManager.getLogger(Main.class);


    public static void main(String[] args) throws Exception {

        long result = fibonacci(40);

        System.out.println(result);

        Thread.sleep(30000); // keep application alive 30 seconds
    }

    public static long fibonacci(int n) {

        if (n <= 1)
            return n;

        return fibonacci(n - 1) + fibonacci(n - 2);
    }

}