package roman.dev.accountprocessing.DTO.transaction;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import roman.dev.accountprocessing.Entity.enums.TransactionStatus;

@Getter
@Setter
@Schema(description = "DTO для изменения статуса транзакции")
public class TransactionStatusUpdateDTO {

    @NotNull(message = "Статус транзакции не может быть пустым")
    @Schema(description = "Новый статус транзакции",
            example = "COMPLETE",
            allowableValues = {"ALLOWED", "PROCESSING", "COMPLETE", "BLOCKED", "CANCELLED"},
            requiredMode = Schema.RequiredMode.REQUIRED)
    private TransactionStatus status;
}