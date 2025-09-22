package roman.dev.clientprocessing.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import roman.dev.clientprocessing.Entity.enums.ProductKey;

@Entity
@Table(name = "products")
@Getter
@Setter
@RequiredArgsConstructor
public class ProductEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "name", nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(name = "key", nullable = false)
    private ProductKey key;

    @Column(name = "create_date", nullable = false)
    private java.time.LocalDateTime createDate;

    @Column(name = "product_id", nullable = false, unique = true)
    private String productId;
}
