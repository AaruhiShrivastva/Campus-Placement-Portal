package com.placement.portal;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * ╔══════════════════════════════════════════════════════════════════════╗
 * ║         CampusPlacementPortalApplication — Entry Point              ║
 * ╚══════════════════════════════════════════════════════════════════════╝
 *
 * This is the MAIN CLASS of the entire Spring Boot application.
 * Every Spring Boot project has exactly ONE class like this —
 * it is the starting point, similar to public static void main() in any Java program.
 *
 * ── @SpringBootApplication ──────────────────────────────────────────────
 * This single annotation is actually a shortcut for THREE annotations:
 *
 *   1. @Configuration
 *      Marks this class as a source of Spring Bean definitions.
 *      Any @Bean methods defined here will be registered in the
 *      Spring Application Context (the container that manages objects).
 *
 *   2. @EnableAutoConfiguration
 *      Tells Spring Boot to automatically configure the application
 *      based on the JARs present on the classpath.
 *      Examples:
 *        • sees spring-boot-starter-web    → configures DispatcherServlet, Tomcat
 *        • sees spring-boot-starter-jpa    → configures EntityManagerFactory, DataSource
 *        • sees spring-boot-starter-security → configures SecurityFilterChain
 *      This is the "magic" of Spring Boot — convention over configuration.
 *
 *   3. @ComponentScan
 *      Scans the package of this class AND all sub-packages for:
 *        @Component, @Service, @Repository, @Controller, @RestController, etc.
 *      and registers them as Spring Beans automatically.
 *
 *      IMPORTANT: This is WHY the main class must be in the ROOT package
 *      (com.placement.portal). If it were inside a sub-package, it would
 *      not scan sibling packages — a very common beginner mistake!
 *
 * ── @EnableJpaAuditing ──────────────────────────────────────────────────
 * Activates Spring Data JPA's Auditing feature.
 * This allows our entities to use:
 *   @CreatedDate   → auto-populates the 'createdAt' field on insert
 *   @LastModifiedDate → auto-populates the 'updatedAt' field on update
 * We will use this in Phase 2 when building our BaseEntity.
 *
 * ── SpringApplication.run() ─────────────────────────────────────────────
 * This method:
 *   1. Creates the Spring ApplicationContext
 *   2. Starts the embedded Tomcat server
 *   3. Runs all ApplicationRunner / CommandLineRunner beans
 *   4. Loads all auto-configurations
 */
@SpringBootApplication
@EnableJpaAuditing  // Enables @CreatedDate and @LastModifiedDate on entities
public class CampusPlacementPortalApplication {

    public static void main(String[] args) {
        /*
         * SpringApplication.run() bootstraps the entire application.
         *
         * Parameter 1: CampusPlacementPortalApplication.class
         *   → The primary configuration source (this class itself).
         *
         * Parameter 2: args
         *   → Command-line arguments (e.g., --spring.profiles.active=dev).
         *     Passing them here allows Spring to pick them up.
         */
        SpringApplication.run(CampusPlacementPortalApplication.class, args);
    }
}
