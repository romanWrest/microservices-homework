package roman.dev.creditprocessing.DTO.payment;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Schema(description = "DTO для ответа с данными записи реестра платежей")
public class PaymentRegistryResponseDTO {

    @Schema(description = "Уникальный идентификатор записи", example = "1")
    private Long id;

    @Schema(description = "ID продукта в реестре", example = "1")
    private Long productRegistryId;

    @Schema(description = "Дата и время платежа", example = "2024-01-15T14:30:00")
    private LocalDateTime paymentDate;

    @Schema(description = "Общая сумма платежа", example = "15000.50")
    private Double amount;

    @Schema(description = "Сумма процентов в платеже", example = "2500.75")
    private Double interestRateAmount;

    @Schema(description = "Сумма основного долга в платеже", example = "12500.25")
    private Double debtAmount;

    @Schema(description = "Признак просрочки платежа", example = "false")
    private Boolean expired;

    @Schema(description = "Дата и время истечения срока платежа", example = "2024-01-20T23:59:59")
    private LocalDateTime paymentExpirationDate;

    @Schema(description = "Статус просрочки (вычисляемый)", example = "Активный")
    public String getExpiredStatus() {
        if (expired == null) {
            return "Не определен";
        }
        return expired ? "Просрочен" : "Активный";
    }

    @Schema(description = "Признак, истек ли срок платежа на текущий момент")
    public boolean isCurrentlyExpired() {
        if (paymentExpirationDate == null) {
            return false;
        }
        return LocalDateTime.now().isAfter(paymentExpirationDate);
    }
}
