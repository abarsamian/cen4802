import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Main {

    private static final Logger logger = LogManager.getLogger(Main.class);

    public static void main(String[] args) throws Exception {

        logger.info("Application started.");

        int n = 40;
        logger.info("Calculating Fibonacci for n={}", n);

        long result = fibonacci(n);

        logger.info("Calculation complete. Result = {}", result);

        System.out.println(result);

        logger.info("Application will remain running for 30 seconds for monitoring.");

        Thread.sleep(30000);

        logger.info("Application shutting down.");
    }

    public static long fibonacci(int n) {

        if (n <= 1)
            return n;

        return fibonacci(n - 1) + fibonacci(n - 2);
    }
}