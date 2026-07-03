/**
 * JPA Repository interfaces for the Campus Placement Portal.
 *
 * Every interface here:
 *   • Extends JpaRepository<Entity, IdType>
 *   • Is auto-implemented by Spring Data JPA at runtime (no @Impl needed)
 *   • Gets CRUD + Pagination + Sorting methods for free
 *   • Can define custom query methods (Spring Data Query Method naming convention)
 *   • Can use @Query with JPQL or native SQL for complex queries
 *
 * WHY NOT WRITE SQL MANUALLY?
 * Spring Data JPA generates SQL from the method name:
 *   findByEmail(String email) → SELECT * FROM student WHERE email = ?
 *   findByNameContaining(String name) → SELECT * FROM student WHERE name LIKE ?
 *
 * This eliminates boilerplate DAO/DAO-impl classes entirely.
 *
 * Populated in Phase 2 onwards.
 */
package com.placement.portal.repository;
