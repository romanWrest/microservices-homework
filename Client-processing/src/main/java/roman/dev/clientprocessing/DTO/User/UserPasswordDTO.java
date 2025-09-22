package roman.dev.clientprocessing.DTO.User;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "DTO для изменения пароля пользователя")
public class UserPasswordDTO {

    @NotBlank(message = "Текущий пароль не может быть пустым")
    @Schema(description = "Текущий пароль пользователя",
            example = "oldPassword123",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private String currentPassword;

    @NotBlank(message = "Новый пароль не может быть пустым")
    @Size(min = 6, max = 100, message = "Новый пароль должен содержать от 6 до 100 символов")
    @Schema(description = "Новый пароль пользователя",
            example = "newSecurePassword456",
            minLength = 6,
            maxLength = 100,
            requiredMode = Schema.RequiredMode.REQUIRED)
    private String newPassword;
}
