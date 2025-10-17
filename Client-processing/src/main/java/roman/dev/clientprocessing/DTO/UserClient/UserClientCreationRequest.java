package roman.dev.clientprocessing.DTO.UserClient;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import roman.dev.clientprocessing.Entity.enums.DocumentType;

@Getter
@Setter
@Schema(description = "Объект запроса для создания нового пользователя и клиента")
public class UserClientCreationRequest {

    @Schema(description = "Логин для учетной записи пользователя", example = "john_doe", required = true)
    @NotBlank(message = "Логин не может быть пустым")
    @Size(min = 3, max = 50, message = "Логин должен быть от 3 до 50 символов")
    private String login;

    @Schema(description = "Пароль для учетной записи пользователя", example = "12345678", required = true)
    @NotBlank(message = "Пароль не может быть пустым")
    @Size(min = 8, max = 100, message = "Пароль должен быть от 8 до 100 символов")
    private String password;

    @Schema(description = "Адрес электронной почты пользователя", example = "john.doe@example.com", required = true)
    @NotBlank(message = "Email не может быть пустым")
    @Email(message = "Email должен быть действительным")
    private String email;

    @Schema(description = "Имя клиента", example = "Иван", required = true)
    @NotBlank(message = "Имя не может быть пустым")
    @Size(max = 50, message = "Имя не может превышать 50 символов")
    private String firstName;

    @Schema(description = "Отчество клиента (необязательно)", example = "Иванович")
    @Size(max = 50, message = "Отчество не может превышать 50 символов")
    private String middleName;

    @Schema(description = "Фамилия клиента", example = "Иванов", required = true)
    @NotBlank(message = "Фамилия не может быть пустым")
    @Size(max = 50, message = "Фамилия не может превышать 50 символов")
    private String lastName;

    @Schema(description = "Дата рождения клиента (в формате ISO)", example = "1990-01-01", required = true)
    @NotNull(message = "Дата рождения не может быть null")
    private java.time.LocalDate dateOfBirth;

    @Schema(description = "Тип удостоверяющего документа", example = "PASSPORT",
            allowableValues = {"PASSPORT", "INT_PASSPORT", "BIRTH_CERT"},
            required = true)
    @NotNull(message = "Тип документа не может быть null")
    private DocumentType documentType;

    @Schema(description = "Префикс документа (необязательно)", example = "АБ")
    @Size(max = 10, message = "Префикс документа не может превышать 10 символов")
    private String documentPrefix;

    @Schema(description = "Суффикс документа (необязательно)", example = "СД")
    @Size(max = 10, message = "Суффикс документа не может превышать 10 символов")
    private String documentSuffix;
}