package org.example;

import java.util.Properties;
import java.util.Scanner;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Main {
    private static final Logger logger = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        logger.info("Program started");

        try (var is = Main.class.getClassLoader().getResourceAsStream("build-passport.properties")) {
            Properties p = new Properties();
            p.load(is);
            logger.info("Passport: User={}, OS={}, Java={}, Data={}, Message={}",
                p.getProperty("build.user"), p.getProperty("build.os"), p.getProperty("build.java.version"),  p.getProperty("build.date"),  p.getProperty("build.message"));
        } catch (Exception e) {
            logger.warn("Passport not found");
        }

        java.util.Properties p = new java.util.Properties();
        try (java.io.InputStream is = Main.class.getClassLoader().getResourceAsStream("build-passport.properties")) {
            if (is != null) p.load(is);
        } catch (Exception ignored) {}

        System.out.println("Build #" + p.getProperty("build.number") + " | Git: " + p.getProperty("build.git.hash"));

        System.out.println("Result: " + StringProcessor.process("Hello"));

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter text for StringProcessor:");
        
        if (scanner.hasNextLine()) {
            String input = scanner.nextLine();
            
            String result = StringProcessor.process(input);
            
            logger.info("Processed result: {}", result);
        }
        scanner.close();
    }
}

