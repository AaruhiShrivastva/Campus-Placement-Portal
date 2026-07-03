package com.placement.portal.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

/**
 * ╔══════════════════════════════════════════════════════════════════════╗
 * ║                    ApiResponse<T>                                   ║
 * ║              Generic REST API Response Wrapper                      ║
 * ╚══════════════════════════════════════════════════════════════════════╝
 *
 * WHY DO WE NEED A RESPONSE WRAPPER?
 * ─────────────────────────────────────────────────────────────────────
 * Without a wrapper, different endpoints return inconsistent shapes:
 *   GET /students  → [ {...}, {...} ]          ← raw array
 *   POST /login    → { "token": "..." }        ← object
 *   Error          → "Something went wrong"    ← plain string
 *
 * This makes frontend development painful and API contracts unpredictable.
 *
 * With ApiResponse<T>, EVERY endpoint returns the same consistent shape:
 * {
 *   "success"   : true/false,
 *   "message"   : "Human readable message",
 *   "data"      : { ... },         ← the actual payload (can be any type)
 *   "timestamp" : "2026-07-02T14:05:00"
 * }
 *
 * This is a BEST PRACTICE used in real production APIs.
 *
 * ── GENERICS (<T>) ──────────────────────────────────────────────────────
 * T is a type parameter. It means "data" can be ANY Java type:
 *   ApiResponse<StudentDto>      → data is a single student
 *   ApiResponse<List<JobDto>>    → data is a list of jobs
 *   ApiResponse<Map<String,?>>   → data is an arbitrary map
 *   ApiResponse<Void>            → no data (e.g., delete operations)
 * The compiler enforces type safety — no casting needed by the caller.
 *
 * ── @Getter (Lombok) ────────────────────────────────────────────────────
 * Generates a public getter for every field:
 *   getSuccess(), getMessage(), getData(), getTimestamp()
 * Jackson (JSON library) uses these getters to serialize the object to JSON.
 *
 * ── @Builder (Lombok) ───────────────────────────────────────────────────
 * Generates a fluent Builder class, enabling:
 *   ApiResponse.<StudentDto>builder()
 *       .success(true)
 *       .message("Student found")
 *       .data(studentDto)
 *       .timestamp(LocalDateTime.now())
 *       .build();
 *
 * This is cleaner than constructors with many parameters.
 *
 * ── @JsonInclude(NON_NULL) ──────────────────────────────────────────────
 * Tells Jackson: do NOT include fields that are null in the JSON output.
 * Example: A DELETE response has no data, so "data" won't appear in JSON.
 * Without this: { "success": true, "message": "Deleted", "data": null }
 * With this:    { "success": true, "message": "Deleted" }
 * Cleaner API output!
 */
@Getter
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> {

    /**
     * Indicates whether the operation succeeded.
     * true  → 2xx HTTP status, operation completed successfully
     * false → 4xx/5xx HTTP status, operation failed
     */
    private final boolean success;

    /**
     * Human-readable message for the frontend / API consumer.
     * Examples: "Login successful", "Student not found", "Validation failed"
     */
    private final String message;

    /**
     * The actual payload. Type is T (generic).
     *
     * Examples:
     *   data = StudentResponseDto   (for GET /students/{id})
     *   data = List<JobDto>         (for GET /jobs)
     *   data = Map<String,Object>   (for health check)
     *   data = null                 (for DELETE — omitted by @JsonInclude)
     */
    private final T data;

    /**
     * ISO-8601 timestamp of when this response was generated.
     * Useful for debugging, logging, and caching validation.
     */
    private final LocalDateTime timestamp;

    // ─────────────────────────────────────────────────────────────────────
    // STATIC FACTORY METHODS (convenience builders)
    // ─────────────────────────────────────────────────────────────────────
    // These methods allow callers to create responses without remembering
    // to set 'timestamp' every time — it is always set to "now".
    //
    // WHY STATIC FACTORY METHODS OVER CONSTRUCTORS?
    //   1. They have descriptive names: success() vs failure() vs error()
    //   2. They can enforce business rules (timestamp is always now)
    //   3. They provide a convenient API that hides the Builder complexity
    // ─────────────────────────────────────────────────────────────────────

    /**
     * Creates a successful response WITH data payload.
     *
     * Usage: return ApiResponse.success("Student found", studentDto);
     *
     * @param message Descriptive success message
     * @param data    The response payload
     * @param <T>     Type of the data
     * @return ApiResponse with success=true, data, and current timestamp
     */
    public static <T> ApiResponse<T> success(String message, T data) {
        return ApiResponse.<T>builder()
                .success(true)
                .message(message)
                .data(data)
                .timestamp(LocalDateTime.now())
                .build();
    }

    /**
     * Creates a successful response WITHOUT a data payload.
     * Used for operations like DELETE, where there is nothing to return.
     *
     * Usage: return ApiResponse.success("Job deleted successfully");
     *
     * @param message Descriptive success message
     * @return ApiResponse with success=true and current timestamp
     */
    public static <T> ApiResponse<T> success(String message) {
        return ApiResponse.<T>builder()
                .success(true)
                .message(message)
                .timestamp(LocalDateTime.now())
                .build();
    }

    /**
     * Creates a failure response (client or server error).
     * Used in GlobalExceptionHandler for all error cases.
     *
     * Usage: return ApiResponse.error("Email already registered");
     *
     * @param message Descriptive error message
     * @return ApiResponse with success=false and current timestamp
     */
    public static <T> ApiResponse<T> error(String message) {
        return ApiResponse.<T>builder()
                .success(false)
                .message(message)
                .timestamp(LocalDateTime.now())
                .build();
    }

    /**
     * Creates a failure response WITH error details.
     * Used when you want to return structured error info (e.g., validation errors).
     *
     * Usage: return ApiResponse.error("Validation failed", errorMap);
     *
     * @param message Error message
     * @param data    Error details (e.g., Map of field → error messages)
     * @return ApiResponse with success=false, data, and current timestamp
     */
    public static <T> ApiResponse<T> error(String message, T data) {
        return ApiResponse.<T>builder()
                .success(false)
                .message(message)
                .data(data)
                .timestamp(LocalDateTime.now())
                .build();
    }
}
