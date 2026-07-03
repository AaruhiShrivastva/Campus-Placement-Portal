package com.placement.portal.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

/**
 * ╔══════════════════════════════════════════════════════════════════════╗
 * ║                     SecurityConfig (Phase 1)                        ║
 * ║         Temporary permissive config for development setup           ║
 * ╚══════════════════════════════════════════════════════════════════════╝
 *
 * WHY DO WE NEED THIS IN PHASE 1?
 * ─────────────────────────────────────────────────────────────────────
 * The moment you add 'spring-boot-starter-security' to pom.xml, Spring
 * Boot's auto-configuration LOCKS DOWN every endpoint by default.
 *
 * Without any SecurityConfig, hitting GET /api/health would return:
 *   HTTP 401 Unauthorized (or redirect to a login form)
 * even though we haven't written any security logic yet!
 *
 * This class exists to TEMPORARILY open all endpoints during Phase 1
 * so we can verify the project structure works.
 *
 * ⚠ THIS IS DEVELOPMENT-ONLY. In Phase 3 (JWT), this class will be
 * completely replaced with a proper JWT-based security configuration.
 *
 * ── @Configuration ──────────────────────────────────────────────────────
 * Marks this class as a Spring configuration class.
 * Spring will process all @Bean methods inside it and register the
 * returned objects as Spring-managed beans in the Application Context.
 *
 * ── @EnableWebSecurity ──────────────────────────────────────────────────
 * Activates Spring Security's web security support.
 * Without this, Spring Security does not intercept HTTP requests.
 * It imports the WebSecurityConfiguration class which sets up the
 * security filter chain.
 *
 * ── @Bean ───────────────────────────────────────────────────────────────
 * Tells Spring: "This method returns an object that should be managed
 * by the Spring container (the ApplicationContext)."
 *
 * Lifecycle:
 *   1. Spring calls this method once (by default, beans are singletons)
 *   2. The returned object is stored in the ApplicationContext
 *   3. Any class that needs a SecurityFilterChain gets this instance injected
 *
 * ── SecurityFilterChain ─────────────────────────────────────────────────
 * The chain of security filters that every HTTP request passes through
 * before reaching your controller. Think of it as a pipeline:
 *   Request → [Filter1] → [Filter2] → ... → [FilterN] → Controller
 *
 * In Phase 3, we'll insert our JwtAuthenticationFilter into this chain.
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    /**
     * Configures the Security Filter Chain.
     *
     * @param http HttpSecurity — a builder for configuring web-based security
     * @return SecurityFilterChain — the configured chain registered with Spring Security
     * @throws Exception — HttpSecurity methods can throw checked exceptions
     *
     * PHASE 1 STRATEGY: permit everything, disable CSRF, stateless sessions.
     * PHASE 3 STRATEGY: permit only /auth/**, require JWT for everything else.
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
            /*
             * CSRF (Cross-Site Request Forgery) Protection — DISABLED
             * ──────────────────────────────────────────────────────────
             * CSRF attacks trick a logged-in user's browser into making
             * unwanted requests. CSRF tokens prevent this.
             *
             * WHY DISABLE? REST APIs using JWT are stateless — they don't
             * use cookies for authentication, so CSRF attacks can't happen.
             * Enabling CSRF on a stateless JWT API would require sending a
             * CSRF token with every request, complicating the frontend.
             *
             * ✓ Safe to disable for JWT-based REST APIs.
             * ✗ NEVER disable for traditional session-based web apps.
             */
            .csrf(AbstractHttpConfigurer::disable)

            /*
             * AUTHORISATION RULES
             * ─────────────────────
             * anyRequest().permitAll() → allow ALL requests without authentication.
             * This is TEMPORARY for Phase 1.
             *
             * Phase 3 will change this to:
             *   .requestMatchers("/api/auth/**").permitAll()
             *   .requestMatchers("/api/admin/**").hasRole("ADMIN")
             *   .anyRequest().authenticated()
             */
            .authorizeHttpRequests(auth -> auth
                .anyRequest().permitAll()
            )

            /*
             * SESSION MANAGEMENT — STATELESS
             * ────────────────────────────────
             * STATELESS means Spring Security will NOT create an HTTP session
             * (HttpSession) for any request.
             *
             * Traditional session-based auth:
             *   Login → Server creates session → Client stores session cookie
             *   Next request → Client sends cookie → Server validates session
             *   PROBLEM: Sessions are stored in server memory → not scalable
             *
             * JWT-based auth (our approach):
             *   Login → Server returns JWT token → Client stores token
             *   Next request → Client sends "Authorization: Bearer <token>" header
             *   Server validates the token itself (no server-side session storage)
             *   BENEFIT: Fully stateless → can scale horizontally (multiple instances)
             */
            .sessionManagement(session -> session
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            );

        return http.build();
    }
}
