package roman.dev.clientprocessing.Entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import roman.dev.clientprocessing.Entity.enums.Status;

@Entity
@Table(name = "client_products")
@Getter
@Setter
@RequiredArgsConstructor
public class ClientProductEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "client_id", nullable = false)
    private Long clientId;

    @Column(name = "product_id")// дважды сохраняю в БД, он у меня равен id который на строке 20
    private Long productId;    // но по возможности хотел бы узнать как стоит поступить

    @Column(name = "open_date", nullable = false)
    private java.time.LocalDateTime openDate;

    @Column(name = "close_date", nullable = false)
    private java.time.LocalDateTime closeDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private Status status;
}
