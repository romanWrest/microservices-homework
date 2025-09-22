package roman.dev.accountprocessing.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import roman.dev.accountprocessing.Entity.enums.CardStatus;

@Entity
@Table(name = "cards")
@Getter
@Setter
@RequiredArgsConstructor
public class CardEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "account_id", nullable = false)
    private Long accountId;

    @Column(name = "card_id", nullable = false)
    private String cardId;

    @Column(name = "payment_system")
    private String paymentSystem;

    @Column(name = "status")
    private CardStatus status;
}
