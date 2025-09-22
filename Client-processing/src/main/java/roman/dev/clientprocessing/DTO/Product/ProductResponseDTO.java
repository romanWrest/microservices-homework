package roman.dev.clientprocessing.DTO.Product;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import roman.dev.clientprocessing.Entity.enums.ProductKey;

import java.time.LocalDateTime;

@Getter
@Setter
@Schema(description = "DTO для ответа с данными продукта")
public class ProductResponseDTO {

    @Schema(description = "ID продукта в базе данных", example = "1")
    private Long id;

    @Schema(description = "Название продукта", example = "Дебетовая карта Premium")
    private String name;

    @Schema(description = "Ключ продукта",
            example = "DC",
            allowableValues = {"DC", "CC", "AC", "IPO", "PC", "PENS", "NS", "INS", "BS"})
    private ProductKey key;

    @Schema(description = "Дата создания продукта", example = "2024-01-15T10:30:00")
    private LocalDateTime createDate;

    @Schema(description = "Уникальный идентификатор продукта", example = "DC-PREMIUM-001")
    private String productId;
}
