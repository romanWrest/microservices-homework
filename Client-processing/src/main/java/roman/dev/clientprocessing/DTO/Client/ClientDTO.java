package roman.dev.clientprocessing.DTO.Client;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import roman.dev.clientprocessing.Entity.enums.DocumentType;

import java.time.LocalDate;

@Getter
@Setter
@Schema(description = "DTO для создания/обновления клиента")
public class ClientDTO {

    @NotBlank(message = "Client ID не может быть пустым")
    @Size(min = 12, max = 12, message = "Client ID должен содержать ровно 12 цифр")
    @Pattern(regexp = "^[0-9]+$", message = "Client ID может содержать только цифры")
    @Pattern(regexp = "^\\d{12}$", message = "Формат clientId: XXFFNNNNNNNN, где XX - номер региона, FF - номер подразделения банка, N - порядковый номер. Например: 770100000001, 770200000023")
    @Schema(description = "Уникальный идентификатор клиента. Формат: XXFFNNNNNNNN, где XX - номер региона, FF - номер подразделения банка, N - порядковый номер",
            example = "770100000001",
            minLength = 12,
            maxLength = 12,
            requiredMode = Schema.RequiredMode.REQUIRED)
    private String clientId;

    @NotNull(message = "User ID не может быть пустым")
    @Positive(message = "User ID должен быть положительным числом")
    @Schema(description = "ID пользователя",
            example = "1",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private Long userId;

    @NotBlank(message = "Имя не может быть пустым")
    @Size(min = 1, max = 50, message = "Имя должно содержать от 1 до 50 символов")
    @Pattern(regexp = "^[a-zA-Zа-яА-ЯёЁ\\s-]+$", message = "Имя может содержать только буквы, пробелы и дефисы")
    @Schema(description = "Имя клиента",
            example = "Иван",
            maxLength = 50,
            requiredMode = Schema.RequiredMode.REQUIRED)
    private String firstName;

    @Size(max = 50, message = "Отчество не должно превышать 50 символов")
    @Pattern(regexp = "^[a-zA-Zа-яА-ЯёЁ\\s-]*$", message = "Отчество может содержать только буквы, пробелы и дефисы")
    @Schema(description = "Отчество клиента",
            example = "Иванович",
            maxLength = 50,
            requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private String middleName;

    @NotBlank(message = "Фамилия не может быть пустой")
    @Size(min = 1, max = 50, message = "Фамилия должна содержать от 1 до 50 символов")
    @Pattern(regexp = "^[a-zA-Zа-яА-ЯёЁ\\s-]+$", message = "Фамилия может содержать только буквы, пробелы и дефисы")
    @Schema(description = "Фамилия клиента",
            example = "Иванов",
            maxLength = 50,
            requiredMode = Schema.RequiredMode.REQUIRED)
    private String lastName;

    @NotNull(message = "Дата рождения не может быть пустой")
    @Past(message = "Дата рождения должна быть в прошлом")
    @Schema(description = "Дата рождения",
            example = "1990-01-15",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDate dateOfBirth;

    @NotNull(message = "Тип документа не может быть пустым")
    @Schema(description = "Тип документа",
            example = "PASSPORT",
            allowableValues = {"PASSPORT", "INT_PASSPORT", "BIRTH_CERT"},
            requiredMode = Schema.RequiredMode.REQUIRED)
    private DocumentType documentType;

    @Size(max = 20, message = "ID документа не должен превышать 20 символов")
    @Pattern(regexp = "^[a-zA-Z0-9]*$", message = "ID документа может содержать только буквы и цифры")
    @Schema(description = "ID документа",
            example = "1234567890",
            maxLength = 20,
            requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private String documentId;

    @Size(max = 10, message = "Префикс документа не должен превышать 10 символов")
    @Pattern(regexp = "^[a-zA-Z0-9]*$", message = "Префикс документа может содержать только буквы и цифры")
    @Schema(description = "Префикс документа",
            example = "SN",
            maxLength = 10,
            requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private String documentPrefix;

    @Size(max = 10, message = "Суффикс документа не должен превышать 10 символов")
    @Pattern(regexp = "^[a-zA-Z0-9]*$", message = "Суффикс документа может содержать только буквы и цифры")
    @Schema(description = "Суффикс документа",
            example = "RU",
            maxLength = 10,
            requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private String documentSuffix;
}