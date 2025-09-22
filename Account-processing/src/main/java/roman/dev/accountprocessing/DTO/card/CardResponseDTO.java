package roman.dev.accountprocessing.DTO.card;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import roman.dev.accountprocessing.Entity.enums.CardStatus;

@Getter
@Setter
@Schema(description = "DTO для ответа с данными карты")
public class CardResponseDTO {

    @Schema(description = "ID карты в базе данных", example = "1")
    private Long id;

    @Schema(description = "ID счета", example = "123")
    private Long accountId;

    @Schema(description = "Номер карты", example = "1234567812345678")
    private String cardId;

    @Schema(description = "Платежная система карты", example = "VISA")
    private String paymentSystem;

    @Schema(description = "Статус карты",
            example = "ACTIVE",
            allowableValues = {"ACTIVE", "BLOCKED", "EXPIRED", "LOST", "STOLEN", "PENDING_ACTIVATION", "CLOSED", "RESTRICTED"})
    private CardStatus status;
}
