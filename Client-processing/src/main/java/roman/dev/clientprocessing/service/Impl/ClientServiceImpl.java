package roman.dev.clientprocessing.service.Impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import roman.dev.clientprocessing.DTO.ClientInfo.ClientInfoDTO;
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
import roman.dev.clientprocessing.service.ClientIdGeneratorService;
import roman.dev.clientprocessing.service.ClientService;

import java.util.Optional;

@Service
@Slf4j
@RequiredArgsConstructor
public class ClientServiceImpl implements ClientService {

    private final UserRepository userRepository;
    private final ClientIdGeneratorService clientIdGeneratorService;
    private final UserClientMapper userClientMapper;
    private final ClientRepository clientRepository;
    private final BlacklistChecker blacklistChecker;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public UserClientCreationResponse registerClient(UserClientCreationRequest request) {

        if (blacklistChecker.isClientInBlacklist(request.getLogin(), request.getEmail())) {
            log.warn("Try registration client from black list: clientId={}, email={}",
                    request.getLogin(), request.getEmail());
            throw new BlacklistException("Client into black list");
        }

        log.info("Begin registration user with email: {}", request.getEmail());
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            log.warn("Try registration with exist email: {}", request.getEmail());
            throw new DuplicateResourceException("Email already exist");
        }

        log.debug("Creating entity user with email: {}", request.getEmail());
        UserEntity userEntity = userClientMapper.toUserEntity(request);
        userEntity = userRepository.save(userEntity);
        log.info("User successfully created, email: {}, ID: {}", request.getEmail(), userEntity.getId());

        ClientEntity clientEntity = userClientMapper.toClientEntity(request);
        // пусть регион по дефолтку 61, а подразделение банка 18, лень добавлять в DTO
        clientEntity.setClientId(clientIdGeneratorService.generateClientId("61", "18"));
        clientEntity.setUserId(userEntity.getId());
        clientEntity.setRole(UserRole.CURRENT_CLIENT);
        clientEntity.setPassword(passwordEncoder.encode(request.getPassword()));
        clientEntity = clientRepository.save(clientEntity);

        return userClientMapper.toUserClientCreationResponse(userEntity, clientEntity);
    }

    @Override
    public ClientInfoDTO getClientInfo(String clientId) {
        Long id;
        try {
            id = Long.valueOf(clientId);
        } catch (NumberFormatException e) {
            log.error("Invalid clientId format: {}", clientId);
            throw new IllegalArgumentException("Client ID must be a valid number");
        }

        Optional<UserEntity> userOptional = userRepository.findById(id);
        if (userOptional.isEmpty()) {
            log.error("User not found for clientId: {}", clientId);
            throw new ResourceNotFoundException("User with ID " + clientId + " not found");
        }

        UserEntity user = userOptional.get();
        if (blacklistChecker.isClientInBlacklist(user.getLogin(), user.getEmail())) {
            log.warn("Client in blacklist: clientId={}, email={}", user.getLogin(), user.getEmail());
            throw new BlacklistException("Client is in blacklist");
        } // для провервки на черный список нужен UserEntity

        Optional<ClientEntity> clientOptional = clientRepository.findById(id);
        if (clientOptional.isEmpty()) {
            log.error("Client not found for clientId: {}", clientId);
            throw new ResourceNotFoundException("Client with ID " + clientId + " not found");
        }

        ClientEntity client = clientOptional.get();

        ClientInfoDTO clientInfoDTO = new ClientInfoDTO();
        clientInfoDTO.setFirstName(client.getFirstName());
        clientInfoDTO.setMiddleName(client.getMiddleName());
        clientInfoDTO.setLastName(client.getLastName());

        return clientInfoDTO;
    }


    /**
     * Блокирует клиента, изменяя его роль на BLOCKED_CLIENT
     */
    @Transactional(rollbackFor = Exception.class)
    public void blockClient(Long clientId) {
        ClientEntity client = clientRepository.findById(clientId)
                .orElseThrow(() -> new ResourceNotFoundException("Client with ID " + clientId + " not found"));

        client.setRole(UserRole.BLOCKED_CLIENT);
        clientRepository.save(client);
        log.info("Client {} has been blocked", clientId);
    }


    /**
     * Разблокирует клиента, изменяя его роль на CURRENT_CLIENT
     */
    @Transactional(rollbackFor = Exception.class)
    public void unblockClient(Long clientId) {
        ClientEntity client = clientRepository.findById(clientId)
                .orElseThrow(() -> new ResourceNotFoundException("Client with ID " + clientId + " not found"));

        client.setRole(UserRole.CURRENT_CLIENT);
        clientRepository.save(client);
        log.info("Client {} has been unblocked", clientId);
    }
}