/**
 * Custom exception classes for the Campus Placement Portal.
 *
 * Planned exceptions (added as modules are built):
 *   • ResourceNotFoundException    → 404 when an entity is not found (Phase 2)
 *   • DuplicateResourceException   → 409 when creating a duplicate resource (Phase 3)
 *   • InvalidCredentialsException  → 401 for bad login attempts (Phase 3)
 *   • FileUploadException          → 400/500 for file processing errors (Phase 7)
 *   • UnauthorizedException        → 403 when role is insufficient (Phase 3)
 *   • BadRequestException          → 400 for generic bad request scenarios
 *
 * WHY CUSTOM EXCEPTIONS INSTEAD OF GENERIC Exception?
 *   • Semantic clarity: ResourceNotFoundException is self-documenting
 *   • Each exception maps to a specific HTTP status in GlobalExceptionHandler
 *   • No if-else chains — just throw the right exception from service
 *   • Cleaner service code (no HTTP concerns in business logic)
 *
 * All custom exceptions extend RuntimeException (unchecked):
 *   • No forced try-catch at every call site
 *   • Spring's @Transactional rolls back on RuntimeException by default
 *
 * Populated starting Phase 2.
 */
package com.placement.portal.exception;
