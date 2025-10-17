package roman.dev.clientprocessing.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.web.servlet.MockMvc;
import roman.dev.clientprocessing.DTO.Auth.LoginRequest;
import roman.dev.clientprocessing.Entity.ClientEntity;
import roman.dev.clientprocessing.Entity.enums.UserRole;
import roman.dev.clientprocessing.repository.ClientRepository;
import roman.dev.clientprocessing.service.JwtUtil;

import java.util.Optional;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@DisplayName("Integration тесты для AuthController")
class AuthControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private ClientRepository clientRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    private ClientEntity clientEntity;

    @BeforeEach
    void setUp() {
        clientEntity = new ClientEntity();
        clientEntity.setId(1L);
        clientEntity.setClientId("611800000001");
        clientEntity.setPassword(passwordEncoder.encode("password123"));
        clientEntity.setRole(UserRole.CURRENT_CLIENT);
        clientEntity.setFirstName("Ivan");
        clientEntity.setLastName("Ivanov");
    }

    @Test
    @DisplayName("POST /auth/login - успешная аутентификация")
    void login_Success() throws Exception {
        LoginRequest request = new LoginRequest();
        request.setUsername("611800000001");
        request.setPassword("password123");

        when(clientRepository.findByClientId(anyString())).thenReturn(Optional.of(clientEntity));

        mockMvc.perform(post("/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.token").exists())
                .andExpect(jsonPath("$.username").value("611800000001"))
                .andExpect(jsonPath("$.role").value("ROLE_CURRENT_CLIENT"))
                .andExpect(jsonPath("$.message").value("Аутентификация успешна"));
    }

    @Test
    @DisplayName("POST /auth/login - неверный пароль")
    void login_WrongPassword() throws Exception {
        LoginRequest request = new LoginRequest();
        request.setUsername("611800000001");
        request.setPassword("wrongpassword");

        when(clientRepository.findByClientId(anyString())).thenReturn(Optional.of(clientEntity));

        mockMvc.perform(post("/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("POST /auth/login - клиент не найден")
    void login_ClientNotFound() throws Exception {
        LoginRequest request = new LoginRequest();
        request.setUsername("999999999999");
        request.setPassword("password123");

        when(clientRepository.findByClientId(anyString())).thenReturn(Optional.empty());

        mockMvc.perform(post("/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("POST /auth/login - пустой username")
    void login_EmptyUsername() throws Exception {
        LoginRequest request = new LoginRequest();
        request.setUsername("");
        request.setPassword("password123");

        mockMvc.perform(post("/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("POST /auth/login - пустой password")
    void login_EmptyPassword() throws Exception {
        // Arrange
        LoginRequest request = new LoginRequest();
        request.setUsername("611800000001");
        request.setPassword("");

        mockMvc.perform(post("/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("POST /auth/login - аутентификация MASTER")
    void login_MasterRole() throws Exception {
        clientEntity.setRole(UserRole.MASTER);
        LoginRequest request = new LoginRequest();
        request.setUsername("611800000001");
        request.setPassword("password123");

        when(clientRepository.findByClientId(anyString())).thenReturn(Optional.of(clientEntity));

        mockMvc.perform(post("/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.role").value("ROLE_MASTER"));
    }

    @Test
    @DisplayName("POST /auth/login - аутентификация BLOCKED_CLIENT")
    void login_BlockedClient() throws Exception {
        clientEntity.setRole(UserRole.BLOCKED_CLIENT);
        LoginRequest request = new LoginRequest();
        request.setUsername("611800000001");
        request.setPassword("password123");

        when(clientRepository.findByClientId(anyString())).thenReturn(Optional.of(clientEntity));

        mockMvc.perform(post("/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.role").value("ROLE_BLOCKED_CLIENT"));
    }
}
