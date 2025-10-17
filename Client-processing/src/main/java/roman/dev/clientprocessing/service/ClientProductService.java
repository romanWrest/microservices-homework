package roman.dev.clientprocessing.service;

import roman.dev.clientprocessing.DTO.ClientProduct.ClientProductRequestDTO;
import roman.dev.clientprocessing.DTO.ClientProduct.ClientProductResponseDTO;

import java.util.List;

public interface ClientProductService {
    ClientProductResponseDTO createClientProduct(ClientProductRequestDTO request);
    List<ClientProductResponseDTO> getAllClientProducts();
    ClientProductResponseDTO getClientProductById(Long id);
    List<ClientProductResponseDTO> getClientProductsByClientId(Long clientId);
    ClientProductResponseDTO updateClientProduct(Long id, ClientProductRequestDTO request);
    void deleteClientProduct(Long id);
}
