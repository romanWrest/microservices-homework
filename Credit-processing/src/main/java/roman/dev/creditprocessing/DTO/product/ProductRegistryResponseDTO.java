package roman.dev.creditprocessing.DTO.product;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Schema(description = "DTO для ответа с данными записи реестра продуктов")
public class ProductRegistryResponseDTO {

    @Schema(description = "ID записи в реестре", example = "1")
    private Long id;

    @Schema(description = "ID клиента", example = "1")
    private Long clientId;

    @Schema(description = "ID счета", example = "123")
    private Long accountId;

    @Schema(description = "ID продукта", example = "1")
    private Long productId;

    @Schema(description = "Процентная ставка по продукту", example = "15.5")
    private Double interestRate;

    @Schema(description = "Дата открытия продукта", example = "2024-01-15T10:30:00")
    private LocalDateTime openDate;
}