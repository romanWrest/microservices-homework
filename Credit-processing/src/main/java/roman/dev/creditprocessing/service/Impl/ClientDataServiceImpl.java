package roman.dev.creditprocessing.service.Impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.common.errors.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import roman.dev.creditprocessing.DTO.ClientInfo.ClientInfoDTO;
import roman.dev.creditprocessing.service.ClientDataService;

@Service
@Slf4j
@RequiredArgsConstructor
public class ClientDataServiceImpl implements ClientDataService {

    private final RestClient restClient;

    @Override
    public ClientInfoDTO getClientInfo(String clientId) {
        if (clientId == null) {
            log.error("clientId is null");
            throw new IllegalArgumentException("clientId cannot be null");
        }
        try {
            return restClient.get()
                    .uri("/{clientId}", clientId)
                    .retrieve()
                    .body(ClientInfoDTO.class);
        } catch (RestClientException e) {
            log.error("Failed to fetch client info for clientId: {}", clientId, e);
            throw new ResourceNotFoundException("Client with ID " + clientId + " not found", e);
        }
    }
}