package roman.dev.accountprocessing.DTO.transaction;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import roman.dev.accountprocessing.Entity.enums.TransactionStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@Schema(description = "DTO для ответа с данными транзакции")
public class TransactionResponseDTO {

    @Schema(description = "ID транзакции в базе данных", example = "1")
    private Long id;

    @Schema(description = "ID счета", example = "123")
    private Long accountId;

    @Schema(description = "ID карты (если применимо)", example = "456")
    private Long cardId;

    @Schema(description = "Тип транзакции", example = "PURCHASE")
    private String type;

    @Schema(description = "Сумма транзакции", example = "1500.75")
    private BigDecimal amount;

    @Schema(description = "Статус транзакции",
            example = "PROCESSING",
            allowableValues = {"ALLOWED", "PROCESSING", "COMPLETE", "BLOCKED", "CANCELLED"})
    private TransactionStatus status;

    @Schema(description = "Временная метка транзакции", example = "2024-01-15T10:30:00")
    private LocalDateTime timestamp;
}