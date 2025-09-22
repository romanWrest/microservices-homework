package roman.dev.clientprocessing.DTO.User;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "DTO для ответа с данными пользователя")
public class UserResponseDTO {

    @Schema(description = "ID пользователя", example = "1")
    private Long id;

    @Schema(description = "Логин пользователя", example = "john_doe")
    private String login;

    @Schema(description = "Email пользователя", example = "john.doe@example.com")
    private String email;
}
