package roman.dev.accountprocessing.DTO.payment;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.Getter;
import lombok.Setter;
import roman.dev.accountprocessing.Entity.enums.PaymentType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@Schema(description = "DTO для обновления платежа")
public class PaymentUpdateDTO {

    @NotNull(message = "ID счета не может быть пустым")
    @Schema(description = "ID счета",
            example = "123",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private Long accountId;

    @NotNull(message = "Дата платежа не может быть пустой")
    @PastOrPresent(message = "Дата платежа не может быть будущей")
    @Schema(description = "Дата платежа",
            example = "2024-01-15T10:30:00",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime paymentDate;

    @NotNull(message = "Сумма платежа не может быть пустой")
    @DecimalMin(value = "0.0", inclusive = false, message = "Сумма платежа должна быть больше 0")
    @Schema(description = "Сумма платежа",
            example = "1000.50",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private BigDecimal amount;

    @NotNull(message = "Тип операции не может быть пустым")
    @Schema(description = "Является ли операция кредитом (зачислением)",
            example = "true",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private Boolean isCredit;

    @PastOrPresent(message = "Дата выполнения платежа не может быть будущей")
    @Schema(description = "Дата выполнения платежа",
            example = "2024-01-15T10:30:00",
            requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private LocalDateTime payedAt;

    @NotNull(message = "Тип платежа не может быть пустым")
    @Schema(description = "Тип платежа",
            example = "TRANSFER",
            allowableValues = {"TRANSFER", "INTERBANK_TRANSFER", "WIRE_TRANSFER"},
            requiredMode = Schema.RequiredMode.REQUIRED)
    private PaymentType type;
}
