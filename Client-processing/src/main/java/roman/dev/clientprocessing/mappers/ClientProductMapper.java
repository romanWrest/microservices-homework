package roman.dev.clientprocessing.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import roman.dev.clientprocessing.DTO.ClientProduct.ClientProductRequestDTO;
import roman.dev.clientprocessing.DTO.ClientProduct.ClientProductResponseDTO;
import roman.dev.clientprocessing.Entity.ClientProductEntity;
import roman.dev.clientprocessing.Entity.ProductEntity;

import java.util.Optional;

@Mapper(componentModel = "spring")
public interface ClientProductMapper {

    @Mappings({
            @Mapping(target = "id", ignore = true)
    })
    ClientProductEntity toEntity(ClientProductRequestDTO request);

    ClientProductResponseDTO toResponse(ClientProductEntity entity);

    ClientProductResponseDTO toResponseForKafka(ProductEntity entity);
}
