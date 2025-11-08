package org.burkina.carnet.sante;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Application principale MOCARD Clean
 * Version Spring Boot ultra-propre sans Spring Security
 */
@SpringBootApplication
public class MocardCleanApplication {

    public static void main(String[] args) {
        SpringApplication.run(MocardCleanApplication.class, args);
        System.out.println("✅ MOCARD Clean démarré !");
    }
}
