package roman.dev.clientprocessing.service;

import roman.dev.clientprocessing.DTO.Product.ProductRequestDTO;
import roman.dev.clientprocessing.DTO.Product.ProductResponseDTO;

import java.util.List;

public interface ProductService {
    ProductResponseDTO createProduct(ProductRequestDTO request);
    List<ProductResponseDTO> getAllProducts();
    ProductResponseDTO getProductById(Long id);
    ProductResponseDTO updateProduct(Long id, ProductRequestDTO request);
    void deleteProduct(Long id);
}
