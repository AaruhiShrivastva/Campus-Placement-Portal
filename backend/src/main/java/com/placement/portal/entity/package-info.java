/**
 * JPA Entity classes for the Campus Placement Portal.
 *
 * Every class here:
 *   • Is annotated with @Entity (mapped to a database table)
 *   • Has a primary key field annotated with @Id and @GeneratedValue
 *   • Extends BaseEntity (for audit fields — createdAt, updatedAt)
 *   • Defines relationships using @OneToOne, @OneToMany, @ManyToOne, @ManyToMany
 *   • Uses Lombok annotations to reduce boilerplate
 *
 * ENTITY VS DTO:
 *   Entity → represents a database table row. Never exposed directly in APIs.
 *   DTO    → represents API request/response data. No DB annotations.
 *   Mapper → converts between Entity ↔ DTO
 *
 * Entities planned for Phase 2:
 *   • BaseEntity   (audit fields shared by all entities)
 *   • Student
 *   • Recruiter
 *   • Company
 *   • Job
 *   • Application
 *   • Resume
 *   • Interview
 *   • Admin / User (for auth — Phase 3)
 *
 * Populated in Phase 2.
 */
package com.placement.portal.entity;
