package roman.dev.clientprocessing.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;
import roman.dev.clientprocessing.DTO.Auth.LoginRequest;
import roman.dev.clientprocessing.DTO.Auth.LoginResponse;
import roman.dev.clientprocessing.Entity.ClientEntity;
import roman.dev.clientprocessing.Entity.enums.UserRole;
import roman.dev.clientprocessing.exception.ResourceNotFoundException;
import roman.dev.clientprocessing.repository.ClientRepository;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Unit тесты для AuthService")
class AuthServiceTest {

    @Mock
    private ClientRepository clientRepository;

    @Mock
    private JwtUtil jwtUtil;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private AuthService authService;

    private LoginRequest loginRequest;
    private ClientEntity clientEntity;

    @BeforeEach
    void setUp() {
        loginRequest = new LoginRequest();
        loginRequest.setUsername("611800000001");
        loginRequest.setPassword("password123");

        clientEntity = new ClientEntity();
        clientEntity.setId(1L);
        clientEntity.setClientId("611800000001");
        clientEntity.setPassword("$2a$10$encodedPassword");
        clientEntity.setRole(UserRole.CURRENT_CLIENT);
        clientEntity.setFirstName("Ivan");
        clientEntity.setLastName("Ivanov");
    }

    @Test
    @DisplayName("Успешная аутентификация")
    void login_Success() {
        when(clientRepository.findByClientId(anyString())).thenReturn(Optional.of(clientEntity));
        when(passwordEncoder.matches(anyString(), anyString())).thenReturn(true);
        when(jwtUtil.generateToken(anyString(), any(UserRole.class))).thenReturn("jwt-token-123");

        LoginResponse response = authService.login(loginRequest);

        assertNotNull(response);
        assertEquals("jwt-token-123", response.getToken());
        assertEquals("611800000001", response.getUsername());
        assertEquals("ROLE_CURRENT_CLIENT", response.getRole());
        assertEquals("Аутентификация успешна", response.getMessage());

        verify(clientRepository).findByClientId("611800000001");
        verify(passwordEncoder).matches("password123", "$2a$10$encodedPassword");
        verify(jwtUtil).generateToken("611800000001", UserRole.CURRENT_CLIENT);
    }

    @Test
    @DisplayName("Ошибка аутентификации - клиент не найден")
    void login_ClientNotFound() {
        when(clientRepository.findByClientId(anyString())).thenReturn(Optional.empty());

        ResourceNotFoundException exception = assertThrows(
                ResourceNotFoundException.class,
                () -> authService.login(loginRequest)
        );

        assertEquals("Неверный логин или пароль", exception.getMessage());
        verify(clientRepository).findByClientId("611800000001");
        verify(passwordEncoder, never()).matches(anyString(), anyString());
        verify(jwtUtil, never()).generateToken(anyString(), any());
    }

    @Test
    @DisplayName("Ошибка аутентификации - неверный пароль")
    void login_WrongPassword() {
        when(clientRepository.findByClientId(anyString())).thenReturn(Optional.of(clientEntity));
        when(passwordEncoder.matches(anyString(), anyString())).thenReturn(false);

        ResourceNotFoundException exception = assertThrows(
                ResourceNotFoundException.class,
                () -> authService.login(loginRequest)
        );

        assertEquals("Неверный логин или пароль", exception.getMessage());
        verify(clientRepository).findByClientId("611800000001");
        verify(passwordEncoder).matches("password123", "$2a$10$encodedPassword");
        verify(jwtUtil, never()).generateToken(anyString(), any());
    }

    @Test
    @DisplayName("Аутентификация заблокированного клиента")
    void login_BlockedClient() {
        clientEntity.setRole(UserRole.BLOCKED_CLIENT);
        when(clientRepository.findByClientId(anyString())).thenReturn(Optional.of(clientEntity));
        when(passwordEncoder.matches(anyString(), anyString())).thenReturn(true);
        when(jwtUtil.generateToken(anyString(), any(UserRole.class))).thenReturn("jwt-token-blocked");

        LoginResponse response = authService.login(loginRequest);

        assertNotNull(response);
        assertEquals("jwt-token-blocked", response.getToken());
        assertEquals("ROLE_BLOCKED_CLIENT", response.getRole());
        verify(jwtUtil).generateToken("611800000001", UserRole.BLOCKED_CLIENT);
    }

    @Test
    @DisplayName("Аутентификация MASTER")
    void login_MasterRole() {
        clientEntity.setRole(UserRole.MASTER);
        when(clientRepository.findByClientId(anyString())).thenReturn(Optional.of(clientEntity));
        when(passwordEncoder.matches(anyString(), anyString())).thenReturn(true);
        when(jwtUtil.generateToken(anyString(), any(UserRole.class))).thenReturn("jwt-token-master");

        LoginResponse response = authService.login(loginRequest);

        assertNotNull(response);
        assertEquals("jwt-token-master", response.getToken());
        assertEquals("ROLE_MASTER", response.getRole());
        verify(jwtUtil).generateToken("611800000001", UserRole.MASTER);
    }
}
