package roman.dev.clientprocessing.DTO.Product;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import roman.dev.clientprocessing.Entity.enums.ProductKey;

import java.time.LocalDateTime;

@Getter
@Setter
@Schema(description = "DTO для создания/обновления продукта")
public class ProductDTO {

    @NotBlank(message = "Название продукта не может быть пустым")
    @Size(min = 1, max = 100, message = "Название продукта должно содержать от 1 до 100 символов")
    @Schema(description = "Название продукта",
            example = "Дебетовая карта Premium",
            maxLength = 100,
            requiredMode = Schema.RequiredMode.REQUIRED)
    private String name;

    @NotNull(message = "Ключ продукта не может быть пустым")
    @Schema(description = "Ключ продукта",
            example = "DC",
            allowableValues = {"DC", "CC", "AC", "IPO", "PC", "PENS", "NS", "INS", "BS"},
            requiredMode = Schema.RequiredMode.REQUIRED)
    private ProductKey key;

    @NotNull(message = "Дата создания не может быть пустой")
    @PastOrPresent(message = "Дата создания не может быть будущей")
    @Schema(description = "Дата создания продукта",
            example = "2024-01-15T10:30:00",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createDate;

    @NotBlank(message = "ID продукта не может быть пустым")
    @Size(min = 3, max = 50, message = "ID продукта должен содержать от 3 до 50 символов")
    @Pattern(regexp = "^(DC|CC|AC|IPO|PC|PENS|NS|INS|BS)\\d+$", message = "ID продукта должен начинаться с кода продукта (DC, CC, AC, IPO, PC, PENS, NS, INS, BS), за которым следуют цифры")
    @Schema(description = "Уникальный идентификатор продукта",
            example = "DC001",
            maxLength = 50,
            requiredMode = Schema.RequiredMode.REQUIRED)
    private String productId;
}
