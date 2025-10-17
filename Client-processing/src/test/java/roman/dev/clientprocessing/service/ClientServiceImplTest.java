package roman.dev.clientprocessing.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;
import roman.dev.clientprocessing.DTO.UserClient.UserClientCreationRequest;
import roman.dev.clientprocessing.DTO.UserClient.UserClientCreationResponse;
import roman.dev.clientprocessing.Entity.ClientEntity;
import roman.dev.clientprocessing.Entity.UserEntity;
import roman.dev.clientprocessing.Entity.enums.UserRole;
import roman.dev.clientprocessing.component.BlacklistChecker;
import roman.dev.clientprocessing.exception.BlacklistException;
import roman.dev.clientprocessing.exception.DuplicateResourceException;
import roman.dev.clientprocessing.exception.ResourceNotFoundException;
import roman.dev.clientprocessing.mappers.UserClientMapper;
import roman.dev.clientprocessing.repository.ClientRepository;
import roman.dev.clientprocessing.repository.UserRepository;
import roman.dev.clientprocessing.service.Impl.ClientServiceImpl;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Unit тесты для ClientServiceImpl")
class ClientServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private ClientIdGeneratorService clientIdGeneratorService;

    @Mock
    private UserClientMapper userClientMapper;

    @Mock
    private ClientRepository clientRepository;

    @Mock
    private BlacklistChecker blacklistChecker;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private ClientServiceImpl clientService;

    private UserClientCreationRequest request;
    private UserEntity userEntity;
    private ClientEntity clientEntity;

    @BeforeEach
    void setUp() {
        request = new UserClientCreationRequest();
        request.setLogin("testuser");
        request.setEmail("test@example.com");
        request.setPassword("password123");
        request.setFirstName("Ivan");
        request.setLastName("Ivanov");

        userEntity = new UserEntity();
        userEntity.setId(1L);
        userEntity.setLogin("testuser");
        userEntity.setEmail("test@example.com");

        clientEntity = new ClientEntity();
        clientEntity.setId(1L);
        clientEntity.setClientId("611800000001");
        clientEntity.setUserId(1L);
        clientEntity.setFirstName("Ivan");
        clientEntity.setLastName("Ivanov");
    }

    @Test
    @DisplayName("Успешная регистрация клиента")
    void registerClient_Success() {
        // Arrange
        when(blacklistChecker.isClientInBlacklist(anyString(), anyString())).thenReturn(false);
        when(userRepository.findByEmail(anyString())).thenReturn(Optional.empty());
        when(userClientMapper.toUserEntity(any())).thenReturn(userEntity);
        when(userRepository.save(any(UserEntity.class))).thenReturn(userEntity);
        when(userClientMapper.toClientEntity(any())).thenReturn(clientEntity);
        when(clientIdGeneratorService.generateClientId(anyString(), anyString())).thenReturn("611800000001");
        when(passwordEncoder.encode(anyString())).thenReturn("encodedPassword");
        when(clientRepository.save(any(ClientEntity.class))).thenReturn(clientEntity);

        UserClientCreationResponse expectedResponse = new UserClientCreationResponse();
        when(userClientMapper.toUserClientCreationResponse(any(), any())).thenReturn(expectedResponse);

        UserClientCreationResponse result = clientService.registerClient(request);

        assertNotNull(result);
        verify(blacklistChecker).isClientInBlacklist("testuser", "test@example.com");
        verify(userRepository).findByEmail("test@example.com");
        verify(userRepository).save(any(UserEntity.class));
        verify(clientRepository).save(argThat(client ->
                client.getRole() == UserRole.CURRENT_CLIENT &&
                client.getPassword().equals("encodedPassword")
        ));
        verify(passwordEncoder).encode("password123");
    }

    @Test
    @DisplayName("Ошибка при регистрации - клиент в черном списке")
    void registerClient_ClientInBlacklist() {
        when(blacklistChecker.isClientInBlacklist(anyString(), anyString())).thenReturn(true);

        assertThrows(BlacklistException.class, () -> clientService.registerClient(request));
        verify(blacklistChecker).isClientInBlacklist("testuser", "test@example.com");
        verify(userRepository, never()).save(any());
        verify(clientRepository, never()).save(any());
    }

    @Test
    @DisplayName("Ошибка при регистрации - email уже существует")
    void registerClient_EmailAlreadyExists() {
        when(blacklistChecker.isClientInBlacklist(anyString(), anyString())).thenReturn(false);
        when(userRepository.findByEmail(anyString())).thenReturn(Optional.of(userEntity));

        assertThrows(DuplicateResourceException.class, () -> clientService.registerClient(request));
        verify(userRepository).findByEmail("test@example.com");
        verify(userRepository, never()).save(any());
        verify(clientRepository, never()).save(any());
    }

    @Test
    @DisplayName("Успешная блокировка клиента")
    void blockClient_Success() {
        Long clientId = 1L;
        when(clientRepository.findById(clientId)).thenReturn(Optional.of(clientEntity));
        when(clientRepository.save(any(ClientEntity.class))).thenReturn(clientEntity);

        clientService.blockClient(clientId);

        verify(clientRepository).findById(clientId);
        verify(clientRepository).save(argThat(client ->
                client.getRole() == UserRole.BLOCKED_CLIENT
        ));
    }

    @Test
    @DisplayName("Ошибка при блокировке - клиент не найден")
    void blockClient_ClientNotFound() {
        Long clientId = 999L;
        when(clientRepository.findById(clientId)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> clientService.blockClient(clientId));
        verify(clientRepository).findById(clientId);
        verify(clientRepository, never()).save(any());
    }

    @Test
    @DisplayName("Успешная разблокировка клиента")
    void unblockClient_Success() {
        Long clientId = 1L;
        clientEntity.setRole(UserRole.BLOCKED_CLIENT);
        when(clientRepository.findById(clientId)).thenReturn(Optional.of(clientEntity));
        when(clientRepository.save(any(ClientEntity.class))).thenReturn(clientEntity);

        clientService.unblockClient(clientId);

        verify(clientRepository).findById(clientId);
        verify(clientRepository).save(argThat(client ->
                client.getRole() == UserRole.CURRENT_CLIENT
        ));
    }

    @Test
    @DisplayName("Ошибка при разблокировке - клиент не найден")
    void unblockClient_ClientNotFound() {
        Long clientId = 999L;
        when(clientRepository.findById(clientId)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> clientService.unblockClient(clientId));
        verify(clientRepository).findById(clientId);
        verify(clientRepository, never()).save(any());
    }
}
