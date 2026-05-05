package com.duoc.veterinaria;

import com.duoc.veterinaria.security.JWTAuthenticationConfig;
import com.duoc.veterinaria.security.LoginController;
import com.duoc.veterinaria.security.MyUserDetailsService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = LoginController.class, excludeAutoConfiguration = {
    org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration.class,
    org.springframework.boot.autoconfigure.security.servlet.SecurityFilterAutoConfiguration.class
})
class HttpRequestTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private JWTAuthenticationConfig jwtAuthenticationConfig;

    @MockitoBean
    private MyUserDetailsService userDetailsService;

    @MockitoBean
    private PasswordEncoder passwordEncoder;

    @Test
    void testLoginSuccess() throws Exception {
        UserDetails userDetails = User.withUsername("admin")
                .password("$2a$10$hashed")
                .roles("USER")
                .build();

        when(userDetailsService.loadUserByUsername("admin")).thenReturn(userDetails);
        when(passwordEncoder.matches("password", "$2a$10$hashed")).thenReturn(true);
        when(jwtAuthenticationConfig.getJWTToken("admin")).thenReturn("Bearer fake.jwt.token");

        mockMvc.perform(post("/login")
                .param("user", "admin")
                .param("password", "password")
                .with(csrf()))
                .andExpect(status().isOk())
                .andExpect(content().string("Bearer fake.jwt.token"));
    }

    @Test
    void testLoginInvalidPassword() {
        UserDetails userDetails = User.withUsername("admin")
            .password("$2a$10$hashed")
            .roles("USER")
            .build();

        when(userDetailsService.loadUserByUsername("admin")).thenReturn(userDetails);
        when(passwordEncoder.matches("wrongpassword", "$2a$10$hashed")).thenReturn(false);

        LoginController controller = new LoginController();
        // inyectamos los mocks manualmente
        org.springframework.test.util.ReflectionTestUtils.setField(controller, "jwtAuthtenticationConfig", jwtAuthenticationConfig);
        org.springframework.test.util.ReflectionTestUtils.setField(controller, "userDetailsService", userDetailsService);
        org.springframework.test.util.ReflectionTestUtils.setField(controller, "passwordEncoder", passwordEncoder);

        assertThrows(RuntimeException.class, () -> {
            controller.login("admin", "wrongpassword");
        });
    }
}