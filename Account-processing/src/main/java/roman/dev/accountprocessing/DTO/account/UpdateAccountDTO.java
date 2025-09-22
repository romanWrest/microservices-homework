package roman.dev.accountprocessing.DTO.account;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import lombok.Getter;
import lombok.Setter;
import roman.dev.accountprocessing.Entity.enums.AccountStatus;

import java.math.BigDecimal;

@Getter
@Setter
@Schema(description = "DTO для обновления счета")
public class UpdateAccountDTO {

    @DecimalMin(value = "0.0", message = "Баланс не может быть отрицательным")
    @Schema(description = "Баланс счета",
            example = "15000.50")
    private BigDecimal balance;

    @DecimalMin(value = "0.0", message = "Процентная ставка не может быть отрицательной")
    @Schema(description = "Процентная ставка",
            example = "5.5")
    private BigDecimal interestRate;

    @Schema(description = "Признак автоматического пересчета баланса",
            example = "true")
    private Boolean isRecalc;

    @Schema(description = "Наличие карты",
            example = "true")
    private Boolean cardExist;

    @Schema(description = "Статус счета",
            example = "ACTIVE",
            allowableValues = {"ACTIVE", "BLOCKED", "CLOSED", "PENDING", "FROZEN", "OVERDRAWN"})
    private AccountStatus status;
}