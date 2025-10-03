package roman.dev.clientprocessing.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import roman.dev.clientprocessing.DTO.UserClient.UserClientCreationRequest;
import roman.dev.clientprocessing.DTO.UserClient.UserClientCreationResponse;
import roman.dev.clientprocessing.Entity.ClientEntity;
import roman.dev.clientprocessing.Entity.UserEntity;

@Mapper(componentModel = "spring")
public interface UserClientMapper {

    @Mappings({
            @Mapping(target = "id", ignore = true),
            @Mapping(target = "userId", ignore = true),
    })
    ClientEntity toClientEntity(UserClientCreationRequest request);

    @Mapping(target = "id", ignore = true)
    UserEntity toUserEntity(UserClientCreationRequest request);

    @Mappings({
            @Mapping(target = "id", ignore = true)
    })
    UserClientCreationResponse toUserClientCreationResponse(UserEntity user, ClientEntity client);
}
