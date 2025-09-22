package roman.dev.accountprocessing.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import roman.dev.accountprocessing.Entity.enums.AccountStatus;

import java.math.BigDecimal;

@Entity
@Table(name = "accounts")
@Getter
@Setter
@RequiredArgsConstructor
public class AccountEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "client_id", nullable = false)
    private Long clientId;

    @Column(name = "product_id", nullable = false)
    private Long productId;

    @Column(name = "balance", precision = 19, scale = 4)
    private BigDecimal balance;

    @Column(name = "interest_rate", precision = 5, scale = 4)
    private BigDecimal interestRate;

    @Column(name = "is_recalc")
    private Boolean isRecalc;

    @Column(name = "card_exist")
    private Boolean cardExist;

    @Column(name = "status")
    private AccountStatus status;
}
