/**
 * Service interfaces for the Campus Placement Portal.
 *
 * PATTERN: Interface + Implementation (service/impl)
 * ─────────────────────────────────────────────────────
 * We define service contracts as interfaces here (e.g., StudentService)
 * and place the concrete implementations in the service.impl package.
 *
 * WHY INTERFACE + IMPL?
 *   1. Loose coupling — controllers depend on the interface, not the class.
 *      You can swap implementations without changing controller code.
 *   2. Easy mocking in unit tests — @MockBean replaces the real impl.
 *   3. Spring's @Transactional proxies work best with interfaces.
 *   4. Mirrors real-world enterprise patterns.
 *
 * Populated in Phase 2 onwards.
 */
package com.placement.portal.service;
