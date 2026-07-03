package com.placement.portal.controller;

import com.placement.portal.dto.response.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * ╔══════════════════════════════════════════════════════════════════════╗
 * ║                      HealthController                               ║
 * ║            Phase 1 — First REST API Endpoint                       ║
 * ╚══════════════════════════════════════════════════════════════════════╝
 *
 * PURPOSE:
 * ─────────────────────────────────────────────────────────────────────
 * This controller serves one endpoint: GET /api/health
 * It acts as a "smoke test" to confirm that:
 *   1. The Spring Boot application started successfully
 *   2. The embedded Tomcat is accepting HTTP requests
 *   3. The entire MVC pipeline (request → controller → response) works
 *
 * In production systems, health endpoints are used by:
 *   • Load balancers (AWS ALB, Nginx) to check if the app is alive
 *   • Kubernetes liveness/readiness probes
 *   • Monitoring dashboards (Datadog, Grafana)
 *
 * ── @RestController ─────────────────────────────────────────────────────
 * This is a COMPOSED annotation (shortcut for two annotations together):
 *
 *   @Controller
 *     → Registers this class as a Spring MVC controller.
 *       Spring's DispatcherServlet will route HTTP requests to this class.
 *
 *   @ResponseBody
 *     → Every method in this class automatically serialises its return
 *       value to the HTTP response body as JSON (via Jackson).
 *       Without @ResponseBody, Spring would try to return a VIEW NAME
 *       (like an HTML template), not a JSON response.
 *
 * Use @Controller (without @ResponseBody) only for MVC apps that render
 * HTML templates (Thymeleaf, JSP). For REST APIs, always use @RestController.
 *
 * ── @RequestMapping("/api/health") ──────────────────────────────────────
 * Maps ALL requests to the path "/api/health" to this controller.
 * This is the BASE path — individual methods can add sub-paths.
 *
 * WHY "/api" prefix?
 * Convention. It clearly separates API endpoints from:
 *   • Static resources (/css, /js, /images)
 *   • Server-rendered HTML pages (if any)
 *   • Actuator endpoints (/actuator/*)
 * Frontend routing doesn't accidentally conflict with backend routes.
 *
 * ── @Tag (Swagger) ──────────────────────────────────────────────────────
 * Groups this controller under "Health & Monitoring" in Swagger UI.
 * Makes the API documentation more organised.
 */
@RestController
@RequestMapping("/api/health")
@Tag(name = "Health & Monitoring", description = "Endpoints for verifying application status")
public class HealthController {

    /**
     * GET /api/health
     * ─────────────────────────────────────────────────────────────────
     * Returns the current status of the application.
     *
     * ── @GetMapping ─────────────────────────────────────────────────────
     * Maps HTTP GET requests to this method.
     *
     * Spring MVC HTTP Method annotations:
     *   @GetMapping    → HTTP GET    (retrieve resource — safe, idempotent)
     *   @PostMapping   → HTTP POST   (create resource)
     *   @PutMapping    → HTTP PUT    (replace resource — idempotent)
     *   @PatchMapping  → HTTP PATCH  (partial update)
     *   @DeleteMapping → HTTP DELETE (remove resource — idempotent)
     *
     * ── ResponseEntity<T> ───────────────────────────────────────────────
     * Represents the COMPLETE HTTP response:
     *   • Status Code (200, 201, 400, 404, 500...)
     *   • Headers (Content-Type, Location, Authorization...)
     *   • Body (the actual response data)
     *
     * WHY NOT just return ApiResponse<T> directly?
     * Returning an object directly gives you no control over the HTTP status.
     * Spring defaults to 200 OK for any non-null return.
     * With ResponseEntity, you explicitly control the status code.
     *
     * Examples:
     *   ResponseEntity.ok(body)                         → 200 OK
     *   ResponseEntity.status(HttpStatus.CREATED).body(body) → 201 Created
     *   ResponseEntity.notFound().build()               → 404 No body
     *   ResponseEntity.status(500).body(errorResponse)  → 500 with body
     *
     * ── @Operation (Swagger) ────────────────────────────────────────────
     * Adds human-readable documentation to this endpoint in Swagger UI.
     * 'summary' → short one-line description
     * 'description' → longer explanation
     *
     * @return ResponseEntity containing ApiResponse with status info and timestamp
     */
    @GetMapping
    @Operation(
        summary = "Check application health",
        description = "Returns the current status of the Campus Placement Portal API server. " +
                      "No authentication required. Use this to verify the application is running."
    )
    public ResponseEntity<ApiResponse<Map<String, Object>>> checkHealth() {

        /*
         * Build the health data payload.
         *
         * Map.of() → creates an immutable map (Java 9+).
         * We use Map<String, Object> because values have different types:
         *   "status"    → String
         *   "version"   → String
         *   "timestamp" → LocalDateTime (Jackson serialises this to ISO-8601 string)
         *
         * In Phase 4+, this could also return:
         *   • database connection status
         *   • active user count
         *   • memory/CPU usage (from Actuator metrics)
         */
        Map<String, Object> healthData = Map.of(
                "status", "UP",
                "application", "Campus Placement Portal",
                "version", "1.0.0",
                "environment", "development",
                "timestamp", LocalDateTime.now()
        );

        /*
         * ResponseEntity.ok()
         * → Sets HTTP status to 200 OK.
         * → body() wraps the ApiResponse as the response body.
         *
         * Jackson automatically:
         *   1. Serialises ApiResponse<Map<String,Object>> to JSON
         *   2. Sets Content-Type: application/json header
         */
        return ResponseEntity.ok(
                ApiResponse.success("Campus Placement Portal is running successfully!", healthData)
        );
    }
}
