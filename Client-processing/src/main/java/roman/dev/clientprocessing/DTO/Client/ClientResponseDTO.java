package roman.dev.clientprocessing.DTO.Client;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import roman.dev.clientprocessing.Entity.enums.DocumentType;

import java.time.LocalDate;

@Getter
@Setter
@Schema(description = "DTO для ответа с данными клиента")
public class ClientResponseDTO {

    @Schema(description = "ID клиента в базе данных", example = "1")
    private Long id;

    @Schema(description = "Уникальный идентификатор клиента", example = "CL123456789")
    private String clientId;

    @Schema(description = "ID пользователя", example = "1")
    private Long userId;

    @Schema(description = "Имя клиента", example = "Иван")
    private String firstName;

    @Schema(description = "Отчество клиента", example = "Иванович")
    private String middleName;

    @Schema(description = "Фамилия клиента", example = "Иванов")
    private String lastName;

    @Schema(description = "Дата рождения", example = "1990-01-15")
    private LocalDate dateOfBirth;

    @Schema(description = "Тип документа", example = "PASSPORT")
    private DocumentType documentType;

    @Schema(description = "ID документа", example = "1234567890")
    private String documentId;

    @Schema(description = "Префикс документа", example = "SN")
    private String documentPrefix;

    @Schema(description = "Суффикс документа", example = "RU")
    private String documentSuffix;
}