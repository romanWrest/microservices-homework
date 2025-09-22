package roman.dev.creditprocessing.DTO.product;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Schema(description = "DTO для обновления записи в реестре продуктов")
public class ProductRegistryUpdateDTO {

    @NotNull(message = "ID клиента не может быть пустым")
    @Positive(message = "ID клиента должен быть положительным числом")
    @Schema(description = "ID клиента",
            example = "1",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private Long clientId;

    @NotNull(message = "ID счета не может быть пустым")
    @Positive(message = "ID счета должен быть положительным числом")
    @Schema(description = "ID счета",
            example = "123",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private Long accountId;

    @NotNull(message = "ID продукта не может быть пустым")
    @Positive(message = "ID продукта должен быть положительным числом")
    @Schema(description = "ID продукта",
            example = "1",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private Long productId;

    @DecimalMin(value = "0.0", message = "Процентная ставка не может быть отрицательной")
    @DecimalMax(value = "100.0", message = "Процентная ставка не может превышать 100%")
    @Schema(description = "Процентная ставка по продукту",
            example = "15.5",
            minimum = "0.0",
            maximum = "100.0",
            requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private Double interestRate;

    @NotNull(message = "Дата открытия не может быть пустой")
    @PastOrPresent(message = "Дата открытия не может быть будущей")
    @Schema(description = "Дата открытия продукта",
            example = "2024-01-15T10:30:00",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime openDate;
}