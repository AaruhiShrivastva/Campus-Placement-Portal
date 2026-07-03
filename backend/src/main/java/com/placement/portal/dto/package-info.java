/**
 * Data Transfer Objects (DTOs) for the Campus Placement Portal.
 *
 * WHY DO WE NEED DTOs? (Critical for interviews!)
 * ─────────────────────────────────────────────────────────────────────
 * DTOs are plain Java objects used to transfer data between layers.
 * They act as a CONTRACT between the API and its consumers.
 *
 * Without DTOs (anti-pattern — exposing entities directly):
 *   ✗ API leaks internal database structure (@Column names, relationships)
 *   ✗ API leaks sensitive fields (passwordHash, internalNotes)
 *   ✗ Jackson serialisation causes infinite loops (bidirectional @OneToMany)
 *   ✗ Any DB schema change breaks the API contract
 *   ✗ No separation between "what you store" and "what you expose"
 *
 * With DTOs (best practice):
 *   ✓ API shape is independent of the database schema
 *   ✓ Sensitive fields (passwords, hashes) are never exposed
 *   ✓ You can include computed fields not present in the DB
 *   ✓ Different DTOs for create/update/response (fine-grained control)
 *   ✓ Validation annotations live on DTOs, not entities
 *
 * SUB-PACKAGES:
 *   dto/request/   → Incoming API request bodies (with @NotNull, @Email etc.)
 *   dto/response/  → Outgoing API response bodies (what the client sees)
 *
 * Populated in Phase 2 onwards.
 */
package com.placement.portal.dto;
