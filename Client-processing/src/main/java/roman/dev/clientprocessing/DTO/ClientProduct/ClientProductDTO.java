package roman.dev.clientprocessing.DTO.ClientProduct;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.Getter;
import lombok.Setter;
import roman.dev.clientprocessing.Entity.enums.Status;

import java.time.LocalDateTime;

@Getter
@Setter
@Schema(description = "DTO для создания/обновления связи клиента с продуктом")
public class ClientProductDTO {

    @NotNull(message = "ID клиента не может быть пустым")
    @Schema(description = "ID клиента",
            example = "1",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private Long clientId;

    @NotNull(message = "ID продукта не может быть пустым")
    @Schema(description = "ID продукта",
            example = "1",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private Long productId;

    @NotNull(message = "Дата открытия не может быть пустой")
    @PastOrPresent(message = "Дата открытия не может быть будущей")
    @Schema(description = "Дата открытия продукта у клиента",
            example = "2024-01-15T10:30:00",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime openDate;

    @Schema(description = "Дата закрытия продукта у клиента",
            example = "2024-12-31T23:59:59",
            requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private LocalDateTime closeDate;

    @NotNull(message = "Статус не может быть пустым")
    @Schema(description = "Статус продукта у клиента",
            example = "ACTIVE",
            allowableValues = {"ACTIVE", "CLOSED", "BLOCKED", "ARRESTED"},
            requiredMode = Schema.RequiredMode.REQUIRED)
    private Status status;
}
