package roman.dev.clientprocessing.service.Impl;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;
import roman.dev.clientprocessing.DTO.Product.ProductRequestDTO;
import roman.dev.clientprocessing.DTO.Product.ProductResponseDTO;
import roman.dev.clientprocessing.Entity.ProductEntity;
import roman.dev.clientprocessing.Entity.enums.ProductKey;
import roman.dev.clientprocessing.exception.ResourceNotFoundException;
import roman.dev.clientprocessing.mappers.ProductMapper;
import roman.dev.clientprocessing.repository.ProductRepository;
import roman.dev.clientprocessing.service.ProductService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;


    @Override
    @Transactional(isolation = Isolation.SERIALIZABLE)
    public ProductResponseDTO createProduct(ProductRequestDTO productRequestDTO) {
        log.info("Creating new product with key: {}", productRequestDTO.getKey());
        try {
            ProductEntity productEntity = productMapper.toEntity(productRequestDTO);
            productEntity.setCreateDate(LocalDateTime.now());
            productEntity = productRepository.save(productEntity);
            log.debug("Saved product entity with id: {}, before set productId", productEntity.getId());
            // можно добавить вычисляемое поле в БД, даже не знаю, оставлю как есть, но самый строгий уровень изоляции поставил
            // индекс на поле тоже стоит

            productEntity.setProductId(String.valueOf(productEntity.getId()) + String.valueOf(productEntity.getKey()));
            productEntity = productRepository.save(productEntity);
            log.info("Updated product with productId: {}", productEntity.getProductId());


            return productMapper.toResponse(productEntity);
        } catch (Exception e) {
            log.error("Failed to create product with key: {}. Error: {}", productRequestDTO.getKey(), e.getMessage());
            throw e;
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductResponseDTO> getAllProducts() {
        log.info("Retrieving all products");
        try {
            List<ProductResponseDTO> products = productRepository.findAll().stream()
                    .map(productMapper::toResponse)
                    .collect(Collectors.toList());
            log.info("Retrieved {} products", products.size());
            return products;
        } catch (Exception e) {
            log.error("Failed to retrieve products. Error: {}", e.getMessage());
            throw e;
        }
    }

    @Override
    @Transactional(readOnly = true)
    public ProductResponseDTO getProductById(Long id) {
        log.info("Retrieving product with id: {}", id);
        try {
            ProductEntity productEntity = productRepository.findById(id)
                    .orElseThrow(() -> {
                        log.error("Product not found with id: {}", id);
                        return new ResourceNotFoundException("Product not found with id: " + id);
                    });
            log.debug("Found product with id: {}", id);
            return productMapper.toResponse(productEntity);
        } catch (EntityNotFoundException e) {
            throw e;
        } catch (Exception e) {
            log.error("Failed to retrieve product with id: {}. Error: {}", id, e.getMessage());
            throw e;
        }
    }

    @Override
    @Transactional
    public ProductResponseDTO updateProduct(Long id, ProductRequestDTO productRequestDTO) {
        log.info("Updating product with id: {}", id);
        try {
            ProductEntity productEntity = productRepository.findById(id)
                    .orElseThrow(() -> {
                        log.error("Product not found with id: {}", id);
                        return new ResourceNotFoundException("Product not found with id: " + id);
                    });

            ProductEntity updatedEntity = productMapper.toEntity(productRequestDTO);
            updatedEntity.setId(id);
            updatedEntity.setProductId(String.format("%s%03d", updatedEntity.getKey().name(), id));
            if (productRepository.existsByProductIdAndIdNot(updatedEntity.getProductId(), id)) {
                log.error("Product with productId {} already exists", updatedEntity.getProductId());
                throw new IllegalStateException("Product with productId " + updatedEntity.getProductId() + " already exists");
            }

            ProductResponseDTO response = productMapper.toResponse(productRepository.save(updatedEntity));
            log.info("Successfully updated product with id: {}", id);
            return response;
        } catch (EntityNotFoundException | IllegalStateException e) {
            throw e;
        } catch (Exception e) {
            log.error("Failed to update product with id: {}. Error: {}", id, e.getMessage());
            throw e;
        }
    }

    @Override
    @Transactional
    public void deleteProduct(Long id) {
        log.info("Deleting product with id: {}", id);
        try {
            ProductEntity productEntity = productRepository.findById(id)
                    .orElseThrow(() -> {
                        log.error("Product not found with id: {}", id);
                        return new ResourceNotFoundException("Product not found with id: " + id);
                    });
            productRepository.delete(productEntity);
            log.info("Successfully deleted product with id: {}", id);
        } catch (ResourceNotFoundException e) {
            throw e;
        } catch (Exception e) {
            log.error("Failed to delete product with id: {}. Error: {}", id, e.getMessage());
            throw e;
        }
    }


}