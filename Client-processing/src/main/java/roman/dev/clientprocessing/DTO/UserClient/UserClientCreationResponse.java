package roman.dev.clientprocessing.DTO.UserClient;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "Объект ответа после успешного создания пользователя и клиента")
public class UserClientCreationResponse {

    @Schema(description = "Уникальный идентификатор клиента формат clientId: XXFFNNNNNNNN, где XX - номер региона, FF - номер подразделения банка, N - порядковый.", example = "770100000001", required = true)
    private String clientId;

    @Schema(description = "Уникальный идентификатор пользователя", example = "123", required = true)
    private Long userId;

    @Schema(description = "Логин созданного пользователя", example = "john_doe", required = true)
    private String login;

    @Schema(description = "Пароль созданного пользователя", example = "12345678", required = true)
    private String password;

    @Schema(description = "Email созданного пользователя", example = "john.doe@example.com", required = true)
    private String email;
}