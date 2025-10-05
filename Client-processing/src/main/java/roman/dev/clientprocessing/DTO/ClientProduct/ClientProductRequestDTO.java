package roman.dev.clientprocessing.DTO.ClientProduct;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import roman.dev.clientprocessing.Entity.enums.Status;

@Getter
@Setter
@Schema(description = "DTO для создания/обновления связи клиента с продуктом")
public class ClientProductRequestDTO {

    @NotNull(message = "ID клиента не может быть пустым")
    @Schema(description = "ID клиента",
            example = "1",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private Long clientId;

    @NotNull(message = "Статус не может быть пустым")
    @Schema(description = "Статус продукта у клиента",
            example = "ACTIVE",
            allowableValues = {"ACTIVE", "CLOSED", "BLOCKED", "ARRESTED"},
            requiredMode = Schema.RequiredMode.REQUIRED)
    private Status status;
}
