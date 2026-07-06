package com.placement.portal;

import com.placement.portal.entity.*;
import com.placement.portal.repository.*;
import com.placement.portal.service.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Integration Tests for User Service.
 * Tests user creation, retrieval, updates, and deletion.
 */
@SpringBootTest
@ActiveProfiles("test")
@Transactional
@DisplayName("UserService Integration Tests")
class UserServiceIntegrationTest {

    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    private User testUser;

    @BeforeEach
    void setUp() {
        userRepository.deleteAll();
        testUser = User.builder()
                .email("test@example.com")
                .password("password123")
                .name("Test User")
                .role(Role.STUDENT)
                .build();
    }

    @Test
    @DisplayName("Should create a new user successfully")
    void testCreateUser() {
        User created = userService.createUser(testUser);

        assertNotNull(created.getId());
        assertEquals("test@example.com", created.getEmail());
        assertEquals("Test User", created.getName());
        assertEquals(Role.STUDENT, created.getRole());
    }

    @Test
    @DisplayName("Should throw exception when email already exists")
    void testCreateUserWithDuplicateEmail() {
        userService.createUser(testUser);

        User duplicate = User.builder()
                .email("test@example.com")
                .password("password456")
                .name("Duplicate User")
                .role(Role.RECRUITER)
                .build();

        assertThrows(IllegalArgumentException.class, () -> userService.createUser(duplicate));
    }

    @Test
    @DisplayName("Should retrieve user by ID")
    void testGetUserById() {
        User created = userService.createUser(testUser);

        Optional<User> retrieved = userService.getUserById(created.getId());

        assertTrue(retrieved.isPresent());
        assertEquals(created.getId(), retrieved.get().getId());
    }

    @Test
    @DisplayName("Should retrieve user by email")
    void testGetUserByEmail() {
        userService.createUser(testUser);

        Optional<User> retrieved = userService.getUserByEmail("test@example.com");

        assertTrue(retrieved.isPresent());
        assertEquals("test@example.com", retrieved.get().getEmail());
    }

    @Test
    @DisplayName("Should update user role")
    void testUpdateUserRole() {
        User created = userService.createUser(testUser);

        User updated = userService.updateUserRole(created.getId(), Role.RECRUITER);

        assertEquals(Role.RECRUITER, updated.getRole());
    }

    @Test
    @DisplayName("Should delete user successfully")
    void testDeleteUser() {
        User created = userService.createUser(testUser);
        Long userId = created.getId();

        userService.deleteUser(userId);

        Optional<User> deleted = userService.getUserById(userId);
        assertFalse(deleted.isPresent());
    }
}
