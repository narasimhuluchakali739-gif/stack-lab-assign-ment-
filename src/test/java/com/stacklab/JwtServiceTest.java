package com.stacklab;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.stacklab.entity.AppUser;
import com.stacklab.entity.Role;
import com.stacklab.security.JwtService;
import org.junit.jupiter.api.Test;
import org.springframework.mock.env.MockEnvironment;

class JwtServiceTest {
    @Test
    void missingSecretFailsClearlyOutsideDevelopment() {
        MockEnvironment environment = new MockEnvironment();
        environment.setActiveProfiles("prod");

        IllegalStateException exception = assertThrows(
                IllegalStateException.class,
                () -> new JwtService("", 86_400_000L, environment));

        assertTrue(exception.getMessage().contains("JWT_SECRET is required"));
    }

    @Test
    void shortSecretFailsClearly() {
        MockEnvironment environment = new MockEnvironment();
        environment.setActiveProfiles("prod");

        IllegalStateException exception = assertThrows(
                IllegalStateException.class,
                () -> new JwtService("too-short", 86_400_000L, environment));

        assertTrue(exception.getMessage().contains("at least 32 UTF-8 bytes"));
    }

    @Test
    void developmentProfileGeneratesAnEphemeralSecretWhenUnset() {
        MockEnvironment environment = new MockEnvironment();
        environment.setActiveProfiles("dev");
        JwtService service = new JwtService("", 86_400_000L, environment);
        AppUser user = new AppUser("Test User", "jwt@example.test", "hash", Role.EMPLOYEE);

        assertEquals("jwt@example.test", service.subject(service.generate(user)));
    }
}
