package roman.dev.accountprocessing.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import roman.dev.accountprocessing.DTO.card.CardCreateDTO;
import roman.dev.accountprocessing.Entity.CardEntity;

@Mapper(componentModel = "spring")
public interface CardMapper {
    @Mappings({
            @Mapping(target = "id", ignore = true)
    })
    CardEntity toEntity (CardCreateDTO dto);
}
