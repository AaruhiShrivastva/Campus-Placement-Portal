/**
 * JWT and Spring Security components for the Campus Placement Portal.
 *
 * Planned classes:
 *   • JwtAuthenticationFilter.java → OncePerRequestFilter that validates JWT
 *   • JwtTokenProvider.java        → Generates and validates JWT tokens
 *   • CustomUserDetailsService.java → Loads UserDetails from the database
 *   • SecurityUtils.java           → Helper to get current authenticated user
 *
 * WHY A SEPARATE 'security' PACKAGE?
 * Security cross-cuts the entire application. Isolating it here keeps
 * SecurityConfig and config/ clean, and makes auditing security logic easy.
 *
 * Populated in Phase 3.
 */
package com.placement.portal.security;
