package example;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Main {
    private static final Logger logger = LogManager.getLogger(Main.class);
    
    public static void main(String[] args) {
        logger.info("Application started");
        
        int result = addNumbers(5, 3);
        logger.info("Result: {}", result);

        try {
            Movie.demonstrateJson();
        } catch (Exception e) {
            logger.error("Error: {}", e.getMessage());
        }
        
        logger.debug("This is a debug message");
        logger.warn("This is a warning");
        logger.error("This is an error");
        
        logger.info("Application finished");
    }
    
    public static int addNumbers(int a, int b) {
        logger.debug("Adding numbers: {} + {}", a, b);
        return a + b;
    }
}
