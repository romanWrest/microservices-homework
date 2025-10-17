package roman.dev.clientprocessing.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import roman.dev.clientprocessing.DTO.Auth.LoginRequest;
import roman.dev.clientprocessing.DTO.Auth.LoginResponse;
import roman.dev.clientprocessing.Entity.ClientEntity;
import roman.dev.clientprocessing.exception.ResourceNotFoundException;
import roman.dev.clientprocessing.repository.ClientRepository;

import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthService {

    private final ClientRepository clientRepository;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;



    public LoginResponse login(LoginRequest request) {
        log.info("Попытка аутентификации пользователя: {}", request.getUsername());

        Optional<ClientEntity> clientOptional = clientRepository.findByClientId(request.getUsername());

        if (clientOptional.isEmpty()) {
            log.warn("Клиент не найден: {}", request.getUsername());
            throw new ResourceNotFoundException("Неверный логин или пароль");
        }

        ClientEntity client = clientOptional.get();

        if (!passwordEncoder.matches(request.getPassword(), client.getPassword())) {
            log.warn("Неверный пароль для клиента: {}", request.getUsername());
            throw new ResourceNotFoundException("Неверный логин или пароль");
        }

        String token = jwtUtil.generateToken(client.getClientId(), client.getRole());

        log.info("Успешная аутентификация клиента: {}, роль: {}", request.getUsername(), client.getRole());

        return LoginResponse.builder()
                .token(token)
                .username(client.getClientId())
                .role(client.getRole().getRoleName())
                .message("Аутентификация успешна")
                .build();
    }
}
