package roman.dev.accountprocessing.DTO.account;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import roman.dev.accountprocessing.Entity.enums.AccountStatus;

import java.math.BigDecimal;

@Getter
@Setter
@Schema(description = "DTO для представления счета")
public class AccountDTO {

    @NotNull(message = "ID счета не может быть пустым")
    @Schema(description = "ID счета", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
    private Long id;

    @NotNull(message = "ID клиента не может быть пустым")
    @Schema(description = "ID клиента", example = "12345", requiredMode = Schema.RequiredMode.REQUIRED)
    private Long clientId;

    @NotNull(message = "ID продукта не может быть пустым")
    @Schema(description = "ID продукта", example = "1001", requiredMode = Schema.RequiredMode.REQUIRED)
    private Long productId;

    @NotNull(message = "Баланс не может быть пустым")
    @DecimalMin(value = "0.0", message = "Баланс не может быть отрицательным")
    @Schema(description = "Баланс счета", example = "15000.50", requiredMode = Schema.RequiredMode.REQUIRED)
    private BigDecimal balance;

    @NotNull(message = "Процентная ставка не может быть пустой")
    @DecimalMin(value = "0.0", message = "Процентная ставка не может быть отрицательной")
    @Schema(description = "Процентная ставка", example = "5.5", requiredMode = Schema.RequiredMode.REQUIRED)
    private BigDecimal interestRate;

    @NotNull(message = "Признак пересчета не может быть пустым")
    @Schema(description = "Признак автоматического пересчета баланса", example = "true", requiredMode = Schema.RequiredMode.REQUIRED)
    private Boolean isRecalc;

    @NotNull(message = "Признак наличия карты не может быть пустым")
    @Schema(description = "Наличие карты", example = "true", requiredMode = Schema.RequiredMode.REQUIRED)
    private Boolean cardExist;

    @NotNull(message = "Статус счета не может быть пустым")
    @Schema(description = "Статус счета",
            example = "ACTIVE",
            allowableValues = {"ACTIVE", "BLOCKED", "CLOSED", "PENDING", "FROZEN", "OVERDRAWN"},
            requiredMode = Schema.RequiredMode.REQUIRED)
    private AccountStatus status;
}