package com.duoc.veterinaria;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import com.duoc.veterinaria.security.JWTAuthenticationConfig;

class JWTAuthenticationConfigTest {

    private JWTAuthenticationConfig config;

    @BeforeEach
    void setUp() {
        config = new JWTAuthenticationConfig();
        ReflectionTestUtils.setField(config, "jwtSecret",
        "ZnJhc2VzbGFyZ2FzcGFyYWNvbG9jYXJjb21vY2xhdmVlbnVucHJvamVjdG9kZWVtZXBsb3BhcmFqd3Rjb25zcHJpbmdzZWN1cml0eQ==bWlwcnVlYmFkZWVqbXBsb3BhcmFiYXNlNjQ=");
    }

    @Test
    void testGetJWTToken() {
        String token = config.getJWTToken("admin");
        assertNotNull(token);
        assertTrue(token.startsWith("Bearer "));
    }
}