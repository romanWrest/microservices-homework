package roman.dev.clientprocessing.service.Impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;
import roman.dev.clientprocessing.DTO.ClientProduct.ClientProductRequestDTO;
import roman.dev.clientprocessing.DTO.ClientProduct.ClientProductResponseDTO;
import roman.dev.clientprocessing.Entity.ClientProductEntity;
import roman.dev.clientprocessing.Entity.ProductEntity;
import roman.dev.clientprocessing.Entity.enums.ProductKey;
import roman.dev.clientprocessing.exception.ResourceNotFoundException;
import roman.dev.clientprocessing.kafka.ProducerKafka;
import roman.dev.clientprocessing.mappers.ClientProductMapper;
import roman.dev.clientprocessing.repository.ClientProductRepository;
import roman.dev.clientprocessing.repository.ProductRepository;
import roman.dev.clientprocessing.service.ClientProductService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class ClientProductServiceImpl implements ClientProductService {

    private final ClientProductRepository clientProductRepository;
    private final ProductRepository productRepository;
    private final ClientProductMapper clientProductMapper;
    private final ProducerKafka producer;


    @Override
    @Transactional(isolation = Isolation.SERIALIZABLE)//потому что два раза достаем из БД и в топик еще отправляем
    public ClientProductResponseDTO createClientProduct(ClientProductRequestDTO request) {
        ClientProductEntity entity = clientProductMapper.toEntity(request);
        entity.setOpenDate(LocalDateTime.now());
        entity.setCloseDate(LocalDateTime.now().plusYears(4));
        entity = clientProductRepository.save(entity);
        entity.setProductId(entity.getId());

        entity = clientProductRepository.save(entity);
        ProductEntity productEntity = productRepository.findById(request.getClientId())
                .orElseThrow(() -> new ResourceNotFoundException("ClientProduct not found with id: " + request.getClientId()));
        ClientProductResponseDTO responseDTO = clientProductMapper.toResponseForKafka(productEntity);

        determinateTopicAndSend(productEntity.getKey(), producer, responseDTO);

        return clientProductMapper.toResponse(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ClientProductResponseDTO> getAllClientProducts() {
        return clientProductRepository.findAll()
                .stream()
                .map(clientProductMapper::toResponse)
                .collect(Collectors.toList());
    }


    @Override
    @Transactional(readOnly = true)
    public ClientProductResponseDTO getClientProductById(Long id) {
        ClientProductEntity entity = clientProductRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("ClientProduct not found with id: " + id));
        return clientProductMapper.toResponse(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ClientProductResponseDTO> getClientProductsByClientId(Long clientId) {
        List<ClientProductEntity> clientProducts = clientProductRepository.findByClientId(clientId);
        return clientProducts.stream()
                .map(clientProductMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public ClientProductResponseDTO updateClientProduct(Long id, ClientProductRequestDTO request) {
        ClientProductEntity clientProduct = clientProductRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("ClientProduct not found with id: " + id));

        clientProduct = clientProductMapper.toEntity(request);


        return clientProductMapper.toResponse(clientProduct);
    }

    @Override
    @Transactional
    public void deleteClientProduct(Long id) {
        if (!clientProductRepository.existsById(id)) {
            throw new ResourceNotFoundException("ClientProduct not found with id: " + id);
        }
        clientProductRepository.deleteById(id);
    }

    private void determinateTopicAndSend(ProductKey productKey, ProducerKafka kafka, ClientProductResponseDTO clientProductResponseDTO) {
        log.debug("Determining Kafka topic for product key: {}", productKey);
        try {
            switch (productKey) {
                case DC:
                case CC:
                case NS:
                case PENS:
                    kafka.sendToClientProducts(clientProductResponseDTO);
                    log.debug("Selected topic 'client_products' for key: {}", productKey);
                case IPO:
                case PC:
                case AC:
                    kafka.sendToClientCreditProducts(clientProductResponseDTO);
                    log.debug("Selected topic 'client_credit_products' for key: {}", productKey);
                default:
                    log.error("Unknown product key: {}", productKey);
                    throw new IllegalArgumentException("Unknown product key: " + productKey);
            }
        } catch (Exception e) {
            log.error("Failed to determine topic for product key: {}. Error: {}", productKey, e.getMessage());
            throw e;
        }
    }
}

