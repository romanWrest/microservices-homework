package roman.dev.creditprocessing.DTO.payment;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Schema(description = "DTO для частичного обновления записи реестра платежей")
public class PaymentRegistryUpdateDTO {

    @Schema(description = "Дата и время платежа", example = "2024-01-15T14:30:00")
    private LocalDateTime paymentDate;

    @PositiveOrZero(message = "Сумма платежа не может быть отрицательной")
    @Schema(description = "Общая сумма платежа", example = "15000.50")
    private Double amount;

    @PositiveOrZero(message = "Сумма процентов не может быть отрицательной")
    @Schema(description = "Сумма процентов в платеже", example = "2500.75")
    private Double interestRateAmount;

    @PositiveOrZero(message = "Сумма долга не может быть отрицательной")
    @Schema(description = "Сумма основного долга в платеже", example = "12500.25")
    private Double debtAmount;

    @Schema(description = "Признак просрочки платежа", example = "false")
    private Boolean expired;

    @Schema(description = "Дата и время истечения срока платежа", example = "2024-01-20T23:59:59")
    private LocalDateTime paymentExpirationDate;
}
