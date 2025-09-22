package roman.dev.accountprocessing.DTO.transaction;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import roman.dev.accountprocessing.Entity.enums.TransactionStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@Schema(description = "DTO для обновления транзакции")
public class TransactionUpdateDTO {

    @NotNull(message = "ID счета не может быть пустым")
    @Positive(message = "ID счета должен быть положительным числом")
    @Schema(description = "ID счета",
            example = "123",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private Long accountId;

    @Positive(message = "ID карты должен быть положительным числом")
    @Schema(description = "ID карты (если применимо)",
            example = "456",
            requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private Long cardId;

    @NotBlank(message = "Тип транзакции не может быть пустым")
    @Schema(description = "Тип транзакции",
            example = "PURCHASE",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private String type;

    @NotNull(message = "Сумма транзакции не может быть пустой")
    @DecimalMin(value = "0.0", inclusive = false, message = "Сумма транзакции должна быть больше 0")
    @Schema(description = "Сумма транзакции",
            example = "1500.75",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private BigDecimal amount;

    @NotNull(message = "Статус транзакции не может быть пустым")
    @Schema(description = "Статус транзакции",
            example = "PROCESSING",
            allowableValues = {"ALLOWED", "PROCESSING", "COMPLETE", "BLOCKED", "CANCELLED"},
            requiredMode = Schema.RequiredMode.REQUIRED)
    private TransactionStatus status;

    @NotNull(message = "Временная метка не может быть пустой")
    @PastOrPresent(message = "Временная метка не может быть будущей")
    @Schema(description = "Временная метка транзакции",
            example = "2024-01-15T10:30:00",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime timestamp;
}