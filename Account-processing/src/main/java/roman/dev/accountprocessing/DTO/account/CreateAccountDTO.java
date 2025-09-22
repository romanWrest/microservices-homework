package roman.dev.accountprocessing.DTO.account;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;
import roman.dev.accountprocessing.Entity.enums.AccountStatus;

import java.math.BigDecimal;

@Getter
@Setter
@Schema(description = "DTO для создания нового счета")
public class CreateAccountDTO {

    @NotNull(message = "ID клиента не может быть пустым")
    @Positive(message = "ID клиента должен быть положительным числом")
    @Schema(description = "ID клиента",
            example = "12345",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private Long clientId;

    @NotNull(message = "ID продукта не может быть пустым")
    @Positive(message = "ID продукта должен быть положительным числом")
    @Schema(description = "ID продукта",
            example = "1001",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private Long productId;

    @DecimalMin(value = "0.0", message = "Баланс не может быть отрицательным")
    @Schema(description = "Начальный баланс",
            example = "0.00",
            defaultValue = "0.00")
    private BigDecimal balance = BigDecimal.ZERO;

    @DecimalMin(value = "0.0", message = "Процентная ставка не может быть отрицательной")
    @Schema(description = "Процентная ставка",
            example = "5.5",
            defaultValue = "0.0")
    private BigDecimal interestRate = BigDecimal.ZERO;

    @Schema(description = "Признак автоматического пересчета баланса",
            example = "false",
            defaultValue = "false")
    private Boolean isRecalc = false;

    @Schema(description = "Наличие карты",
            example = "false",
            defaultValue = "false")
    private Boolean cardExist = false;

    @Schema(description = "Статус счета",
            example = "PENDING",
            allowableValues = {"ACTIVE", "BLOCKED", "CLOSED", "PENDING", "FROZEN", "OVERDRAWN"},
            defaultValue = "PENDING")
    private AccountStatus status = AccountStatus.PENDING;
}