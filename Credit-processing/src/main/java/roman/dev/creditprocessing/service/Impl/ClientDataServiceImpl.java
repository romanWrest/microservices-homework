package roman.dev.creditprocessing.service.Impl;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import roman.dev.creditprocessing.DTO.ClientInfo.ClientInfoDTO;
import roman.dev.creditprocessing.service.ClientDataService;

@Service
public class ClientDataServiceImpl implements ClientDataService {
    private final RestTemplate restTemplate;
    private final String clientProcessingUrl = "http://8082/api/clients/";

    public ClientDataServiceImpl(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Override
    public ClientInfoDTO getClientInfo(String clientId) {
        return restTemplate.getForObject(clientProcessingUrl + clientId, ClientInfoDTO.class);
    }
}
