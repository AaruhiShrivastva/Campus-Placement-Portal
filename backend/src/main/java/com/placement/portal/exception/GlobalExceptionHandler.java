package com.placement.portal.exception;

import com.placement.portal.dto.response.ApiResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

/**
 * ╔══════════════════════════════════════════════════════════════════════╗
 * ║                  GlobalExceptionHandler                             ║
 * ║           Centralised Error Handling for ALL Controllers            ║
 * ╚══════════════════════════════════════════════════════════════════════╝
 *
 * PROBLEM WITHOUT GLOBAL EXCEPTION HANDLING:
 * ─────────────────────────────────────────────────────────────────────
 * Without this class, every controller method would need try-catch blocks:
 *
 *   @GetMapping("/{id}")
 *   public ResponseEntity<?> getStudent(@PathVariable Long id) {
 *       try {
 *           Student s = studentService.findById(id);
 *           return ResponseEntity.ok(s);
 *       } catch (StudentNotFoundException ex) {
 *           return ResponseEntity.status(404).body("Not found");
 *       } catch (Exception ex) {
 *           return ResponseEntity.status(500).body("Server error");
 *       }
 *   }
 *
 * This leads to:
 *   • Massive code duplication across every controller
 *   • Inconsistent error response shapes
 *   • Business logic tangled with error handling
 *
 * SOLUTION: @RestControllerAdvice
 * ─────────────────────────────────────────────────────────────────────
 * This class intercepts exceptions thrown by ANY controller in the app
 * and maps them to clean, consistent HTTP responses.
 * Controllers can simply throw exceptions — this class handles the rest.
 *
 * ── @RestControllerAdvice ───────────────────────────────────────────────
 * = @ControllerAdvice + @ResponseBody
 *
 * @ControllerAdvice → marks this class as a global error handler.
 *   Spring registers it in the DispatcherServlet's handler mapping.
 *   When an exception bubbles up from any controller, Spring routes it here.
 *
 * @ResponseBody → ensures the return value is written to the HTTP response
 *   body as JSON (via Jackson), not rendered as a view template.
 *
 * ── @ExceptionHandler(SomeException.class) ──────────────────────────────
 * Tells Spring: "When SomeException is thrown anywhere, call this method."
 * The method receives the exception and returns an appropriate HTTP response.
 *
 * ── @Slf4j (Lombok) ─────────────────────────────────────────────────────
 * Generates a private static final Logger field:
 *   private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);
 * We use it to log errors at the appropriate severity level.
 *
 * NOTE: This is a SKELETON in Phase 1.
 *       Additional handlers (ResourceNotFoundException, etc.) will be
 *       added in Phase 3 as custom exceptions are introduced.
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    // ─────────────────────────────────────────────────────────────────────
    // 1. VALIDATION ERRORS — @Valid / @Validated on @RequestBody
    // ─────────────────────────────────────────────────────────────────────
    /**
     * Handles errors thrown when request body validation fails.
     *
     * When is this triggered?
     * When a @RequestBody DTO fails its @NotNull/@NotBlank/@Email etc. constraints.
     *
     * Example request that triggers this:
     *   POST /api/auth/register
     *   { "email": "not-an-email", "password": "" }
     *
     * Spring throws MethodArgumentNotValidException automatically.
     * This handler catches it and returns a map of field → error message.
     *
     * HTTP Status: 400 Bad Request
     *
     * Sample Response:
     * {
     *   "success": false,
     *   "message": "Validation failed",
     *   "data": {
     *     "email": "must be a valid email address",
     *     "password": "must not be blank"
     *   },
     *   "timestamp": "2026-07-02T14:05:00"
     * }
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Map<String, String>>> handleValidationErrors(
            MethodArgumentNotValidException ex) {

        // Collect all field-level validation errors into a Map
        Map<String, String> errors = new HashMap<>();

        /*
         * getBindingResult() → the result of the validation process
         * getFieldErrors()   → list of errors per field
         * Each FieldError contains:
         *   getField()          → the DTO field name (e.g., "email")
         *   getDefaultMessage() → the constraint message (e.g., "must not be blank")
         */
        for (FieldError fieldError : ex.getBindingResult().getFieldErrors()) {
            errors.put(fieldError.getField(), fieldError.getDefaultMessage());
        }

        log.warn("Validation failed: {}", errors);

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(ApiResponse.error("Validation failed. Please check the request data.", errors));
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse<Void>> handleResourceNotFound(ResourceNotFoundException ex) {
        log.warn("Resource not found: {}", ex.getMessage());
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(ApiResponse.error(ex.getMessage()));
    }

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ApiResponse<Void>> handleBadRequest(BadRequestException ex) {
        log.warn("Bad request: {}", ex.getMessage());
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(ApiResponse.error(ex.getMessage()));
    }

    @ExceptionHandler(UnauthorizedException.class)
    public ResponseEntity<ApiResponse<Void>> handleUnauthorized(UnauthorizedException ex) {
        log.warn("Unauthorized access: {}", ex.getMessage());
        return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body(ApiResponse.error(ex.getMessage()));
    }

    @ExceptionHandler(ForbiddenException.class)
    public ResponseEntity<ApiResponse<Void>> handleForbidden(ForbiddenException ex) {
        log.warn("Forbidden access: {}", ex.getMessage());
        return ResponseEntity
                .status(HttpStatus.FORBIDDEN)
                .body(ApiResponse.error(ex.getMessage()));
    }

    @ExceptionHandler(org.springframework.web.multipart.MaxUploadSizeExceededException.class)
    public ResponseEntity<ApiResponse<Void>> handleMaxUploadSizeExceeded(
            org.springframework.web.multipart.MaxUploadSizeExceededException ex) {
        log.warn("Upload size exceeded: {}", ex.getMessage());
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(ApiResponse.error("File size limit exceeded. Maximum upload size allowed is 10MB."));
    }

    // ─────────────────────────────────────────────────────────────────────
    // 3. CATCH-ALL — any unexpected exception
    // ─────────────────────────────────────────────────────────────────────
    /**
     * Fallback handler for any exception not handled by a specific handler above.
     * This ensures the app NEVER leaks stack traces or internal error details
     * to the client — a critical security practice.
     *
     * HTTP Status: 500 Internal Server Error
     *
     * In production, this logs the full stack trace server-side but returns
     * a generic message to the client.
     *
     * ⚠ SECURITY NOTE:
     * NEVER return ex.getMessage() directly in production for unexpected exceptions.
     * It can expose internal class names, file paths, or SQL queries.
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Void>> handleGenericException(Exception ex) {
        // Log the full exception server-side for debugging
        log.error("Unexpected error occurred: {}", ex.getMessage(), ex);

        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiResponse.error("An unexpected error occurred. Please try again later."));
    }
}
