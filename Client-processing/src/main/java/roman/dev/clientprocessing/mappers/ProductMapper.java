package roman.dev.clientprocessing.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import roman.dev.clientprocessing.DTO.Product.ProductRequestDTO;
import roman.dev.clientprocessing.DTO.Product.ProductResponseDTO;
import roman.dev.clientprocessing.Entity.ProductEntity;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    @Mappings({
            @Mapping(target = "id", ignore = true),
            @Mapping(target = "productId", ignore = true),
            @Mapping(target = "createDate", ignore = true)
    })
    ProductEntity toEntity(ProductRequestDTO request);

    ProductResponseDTO toResponse(ProductEntity response);
}
