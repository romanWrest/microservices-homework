package roman.dev.clientprocessing.DTO.ClientProduct;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import roman.dev.clientprocessing.Entity.enums.Status;

import java.time.LocalDateTime;

@Getter
@Setter
@Schema(description = "DTO для ответа с данными связи клиента с продуктом и одля отправки в топики client_products/client_credit_products")
public class ClientProductResponseDTO {

    @Schema(description = "ID связи в базе данных", example = "1")
    private Long id;

    @Schema(description = "ID клиента", example = "1")
    private Long clientId;

    @Schema(description = "ID продукта", example = "1")
    private Long productId;

    @Schema(description = "Дата открытия продукта у клиента", example = "2024-01-15T10:30:00")
    private LocalDateTime openDate;

    @Schema(description = "Дата закрытия продукта у клиента", example = "2024-12-31T23:59:59")
    private LocalDateTime closeDate;

    @Schema(description = "Статус продукта у клиента",
            example = "ACTIVE",
            allowableValues = {"ACTIVE", "CLOSED", "BLOCKED", "ARRESTED"})
    private Status status;
}