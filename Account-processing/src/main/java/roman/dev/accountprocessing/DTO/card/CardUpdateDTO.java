package roman.dev.accountprocessing.DTO.card;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import roman.dev.accountprocessing.Entity.enums.CardStatus;

@Getter
@Setter
@Schema(description = "DTO для обновления карты")
public class CardUpdateDTO {

    @NotNull(message = "ID счета не может быть пустым")
    @Schema(description = "ID счета",
            example = "123",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private Long accountId;

    @NotBlank(message = "Номер карты не может быть пустым")
    @Size(min = 16, max = 19, message = "Номер карты должен содержать от 16 до 19 символов")
    @Pattern(regexp = "^[0-9]+$", message = "Номер карты может содержать только цифры")
    @Schema(description = "Номер карты",
            example = "1234567812345678",
            minLength = 16,
            maxLength = 19,
            requiredMode = Schema.RequiredMode.REQUIRED)
    private String cardId;

    @NotBlank(message = "Платежная система не может быть пустой")
    @Size(max = 20, message = "Платежная система не должна превышать 20 символов")
    @Schema(description = "Платежная система карты",
            example = "VISA",
            maxLength = 20,
            requiredMode = Schema.RequiredMode.REQUIRED)
    private String paymentSystem;

    @NotNull(message = "Статус карты не может быть пустым")
    @Schema(description = "Статус карты",
            example = "ACTIVE",
            allowableValues = {"ACTIVE", "BLOCKED", "EXPIRED", "LOST", "STOLEN", "PENDING_ACTIVATION", "CLOSED", "RESTRICTED"},
            requiredMode = Schema.RequiredMode.REQUIRED)
    private CardStatus status;
}
