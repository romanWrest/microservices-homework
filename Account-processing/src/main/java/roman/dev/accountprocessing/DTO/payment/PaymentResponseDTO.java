package roman.dev.accountprocessing.DTO.payment;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import roman.dev.accountprocessing.Entity.enums.PaymentType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@Schema(description = "DTO для ответа с данными платежа")
public class PaymentResponseDTO {

    @Schema(description = "ID платежа в базе данных", example = "1")
    private Long id;

    @Schema(description = "ID счета", example = "123")
    private Long accountId;

    @Schema(description = "Дата платежа", example = "2024-01-15T10:30:00")
    private LocalDateTime paymentDate;

    @Schema(description = "Сумма платежа", example = "1000.50")
    private BigDecimal amount;

    @Schema(description = "Является ли операция кредитом (зачислением)", example = "true")
    private Boolean isCredit;

    @Schema(description = "Дата выполнения платежа", example = "2024-01-15T10:30:00")
    private LocalDateTime payedAt;

    @Schema(description = "Тип платежа",
            example = "TRANSFER",
            allowableValues = {"TRANSFER", "INTERBANK_TRANSFER", "WIRE_TRANSFER"})
    private PaymentType type;
}
