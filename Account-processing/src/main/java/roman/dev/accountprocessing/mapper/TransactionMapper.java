package roman.dev.accountprocessing.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import roman.dev.accountprocessing.DTO.transaction.TransactionMessageDTO;
import roman.dev.accountprocessing.Entity.TransactionEntity;

@Mapper(componentModel = "spring")
public interface TransactionMapper {

    @Mappings({
            @Mapping(target = "id", ignore = true),
            @Mapping(target = "status", ignore = true),
            @Mapping(target = "timestamp", ignore = true)
    })
    TransactionEntity toEntity(TransactionMessageDTO dto);
}
