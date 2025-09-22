package roman.dev.creditprocessing.DTO.payment;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Schema(description = "DTO для создания или обновления записи в реестре платежей")
public class PaymentRegistryDTO {

    @NotNull(message = "ID продукта в реестре не может быть пустым")
    @Schema(description = "ID продукта в реестре", example = "1", required = true)
    private Long productRegistryId;

    @NotNull(message = "Дата платежа не может быть пустой")
    @Schema(description = "Дата и время платежа", example = "2024-01-15T14:30:00", required = true)
    private LocalDateTime paymentDate;

    @NotNull(message = "Сумма платежа не может быть пустой")
    @PositiveOrZero(message = "Сумма платежа не может быть отрицательной")
    @Schema(description = "Общая сумма платежа", example = "15000.50", required = true)
    private Double amount;

    @NotNull(message = "Сумма процентов не может быть пустой")
    @PositiveOrZero(message = "Сумма процентов не может быть отрицательной")
    @Schema(description = "Сумма процентов в платеже", example = "2500.75", required = true)
    private Double interestRateAmount;

    @NotNull(message = "Сумма долга не может быть пустой")
    @PositiveOrZero(message = "Сумма долга не может быть отрицательной")
    @Schema(description = "Сумма основного долга в платеже", example = "12500.25", required = true)
    private Double debtAmount;

    @Schema(description = "Признак просрочки платежа", example = "false")
    private Boolean expired;

    @NotNull(message = "Дата истечения срока платежа не может быть пустой")
    @Schema(description = "Дата и время истечения срока платежа", example = "2024-01-20T23:59:59", required = true)
    private LocalDateTime paymentExpirationDate;
}
