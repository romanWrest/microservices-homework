package roman.dev.accountprocessing.DTO.card;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import roman.dev.accountprocessing.Entity.enums.CardStatus;

@Getter
@Setter
@Schema(description = "DTO для изменения статуса карты")
public class CardStatusUpdateDTO {

    @NotNull(message = "Статус карты не может быть пустым")
    @Schema(description = "Новый статус карты",
            example = "BLOCKED",
            allowableValues = {"ACTIVE", "BLOCKED", "EXPIRED", "LOST", "STOLEN", "PENDING_ACTIVATION", "CLOSED", "RESTRICTED"},
            requiredMode = Schema.RequiredMode.REQUIRED)
    private CardStatus status;
}
