package roman.dev.clientprocessing.service;

import roman.dev.clientprocessing.DTO.ClientInfo.ClientInfoDTO;
import roman.dev.clientprocessing.DTO.UserClient.UserClientCreationRequest;
import roman.dev.clientprocessing.DTO.UserClient.UserClientCreationResponse;

public interface ClientService {
    UserClientCreationResponse registerClient(UserClientCreationRequest request);
    ClientInfoDTO getClientInfo(String clientId);
}
