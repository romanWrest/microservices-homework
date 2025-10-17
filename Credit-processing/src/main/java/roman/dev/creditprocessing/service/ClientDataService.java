package roman.dev.creditprocessing.service;

import roman.dev.creditprocessing.DTO.ClientInfo.ClientInfoDTO;

public interface ClientDataService {
    ClientInfoDTO getClientInfo(String clientId);
}
