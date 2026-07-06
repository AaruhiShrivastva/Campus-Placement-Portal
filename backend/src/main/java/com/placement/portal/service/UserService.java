package com.placement.portal.service;

import com.placement.portal.entity.User;
import com.placement.portal.entity.Role;

import java.util.List;
import java.util.Optional;

/**
 * Service interface for User-related business logic.
 *
 * Responsibilities:
 * - User CRUD operations
 * - User retrieval by email
 * - User validation
 * - User role management
 */
public interface UserService {

    /**
     * Create a new user.
     * 
     * @param user the user entity to create
     * @return the created user with ID
     * @throws IllegalArgumentException if email already exists or validation fails
     */
    User createUser(User user);

    /**
     * Update an existing user.
     *
     * @param userId the ID of the user to update
     * @param user the updated user details
     * @return the updated user
     * @throws IllegalArgumentException if user not found
     */
    User updateUser(Long userId, User user);

    /**
     * Get user by ID.
     *
     * @param userId the user ID
     * @return Optional containing the user if found
     */
    Optional<User> getUserById(Long userId);

    /**
     * Get user by email.
     *
     * @param email the user's email
     * @return Optional containing the user if found
     */
    Optional<User> getUserByEmail(String email);

    /**
     * Get all users.
     *
     * @return list of all users
     */
    List<User> getAllUsers();

    /**
     * Delete user by ID.
     *
     * @param userId the user ID
     * @throws IllegalArgumentException if user not found
     */
    void deleteUser(Long userId);

    /**
     * Check if user exists by email.
     *
     * @param email the email to check
     * @return true if user with email exists
     */
    boolean existsByEmail(String email);

    /**
     * Update user role.
     *
     * @param userId the user ID
     * @param role the new role
     * @return the updated user
     * @throws IllegalArgumentException if user not found
     */
    User updateUserRole(Long userId, Role role);

    /**
     * Update user password.
     *
     * @param userId the user ID
     * @param newPassword the new password (will be encoded)
     * @return the updated user
     * @throws IllegalArgumentException if user not found
     */
    User updateUserPassword(Long userId, String newPassword);
}
