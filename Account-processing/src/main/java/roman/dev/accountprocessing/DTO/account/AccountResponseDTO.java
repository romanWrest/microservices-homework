package roman.dev.accountprocessing.DTO.account;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.Getter;
import lombok.Setter;
import roman.dev.accountprocessing.Entity.enums.AccountStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@Schema(description = "Расширенный DTO для ответа со счетом")
public class AccountResponseDTO {

    @NotNull(message = "ID счета не может быть пустым")
    @Schema(description = "ID счета",
            example = "1",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private Long id;

    @NotNull(message = "ID клиента не может быть пустым")
    @Schema(description = "ID клиента",
            example = "12345",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private Long clientId;

    @NotNull(message = "ID продукта не может быть пустым")
    @Schema(description = "ID продукта",
            example = "1001",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private Long productId;

    @NotNull(message = "Баланс не может быть пустым")
    @DecimalMin(value = "0.0", message = "Баланс не может быть отрицательным")
    @Schema(description = "Баланс счета",
            example = "15000.50",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private BigDecimal balance;

    @NotNull(message = "Процентная ставка не может быть пустой")
    @DecimalMin(value = "0.0", message = "Процентная ставка не может быть отрицательной")
    @Schema(description = "Процентная ставка",
            example = "5.5",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private BigDecimal interestRate;

    @NotNull(message = "Признак пересчета не может быть пустым")
    @Schema(description = "Признак автоматического пересчета баланса",
            example = "true",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private Boolean isRecalc;

    @NotNull(message = "Признак наличия карты не может быть пустым")
    @Schema(description = "Наличие карты",
            example = "true",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private Boolean cardExist;

    @NotNull(message = "Статус счета не может быть пустым")
    @Schema(description = "Статус счета",
            example = "ACTIVE",
            allowableValues = {"ACTIVE", "BLOCKED", "CLOSED", "PENDING", "FROZEN", "OVERDRAWN"},
            requiredMode = Schema.RequiredMode.REQUIRED)
    private AccountStatus status;

    @NotNull(message = "Дата создания не может быть пустой")
    @PastOrPresent(message = "Дата создания не может быть в будущем")
    @Schema(description = "Дата создания счета",
            example = "2024-01-15T10:30:00",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createdAt;

    @PastOrPresent(message = "Дата обновления не может быть в будущем")
    @Schema(description = "Дата последнего обновления",
            example = "2024-01-20T14:25:00")
    private LocalDateTime updatedAt;
}