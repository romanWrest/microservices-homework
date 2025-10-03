package roman.dev.creditprocessing.Entity;

import lombok.Getter;
import lombok.Setter;
import lombok.RequiredArgsConstructor;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@RequiredArgsConstructor
@Entity
@Table(name = "payment_registry")
public class PaymentRegistryEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "product_registry_id", nullable = false)
    private Long productRegistryId;

    @Column(name = "payment_date")
    private LocalDateTime paymentDate;

    @Column(name = "amount", precision = 15, scale = 2)
    private BigDecimal amount;

    @Column(name = "interest_rate_amount", precision = 15, scale = 2)
    private BigDecimal interestRateAmount;

    @Column(name = "debt_amount", precision = 15, scale = 2)
    private BigDecimal debtAmount;

    @Column(name = "expired")
    private Boolean expired;

    @Column(name = "payment_expiration_date")
    private LocalDateTime paymentExpirationDate;

}
