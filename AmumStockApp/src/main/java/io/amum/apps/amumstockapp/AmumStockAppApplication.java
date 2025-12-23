package io.amum.apps.amumstockapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@SpringBootApplication
public class AmumStockAppApplication {

    // Logger for printing messages to the app log
    private static final Logger logger = LoggerFactory.getLogger(AmumStockAppApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(AmumStockAppApplication.class, args);

        // Print hello world to the application log
        logger.info("hello world");
    }

}
