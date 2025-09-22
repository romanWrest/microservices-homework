package roman.dev.clientprocessing.DTO.User;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "DTO для аутентификации пользователя")
public class UserAuthDTO {

    @NotBlank(message = "Логин не может быть пустым")
    @Schema(description = "Логин пользователя",
            example = "john_doe",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private String login;

    @NotBlank(message = "Пароль не может быть пустым")
    @Schema(description = "Пароль пользователя",
            example = "securePassword123",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private String password;
}