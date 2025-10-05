package roman.dev.accountprocessing.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import roman.dev.accountprocessing.Entity.PaymentEntity;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface PaymentRepository extends JpaRepository<PaymentEntity, Long> {
    List<PaymentEntity> findByAccountIdAndPaymentDateBeforeAndPayedAtIsNull(Long id, LocalDateTime transactionTime);

    boolean existsByAccountId(Long id);

    List<PaymentEntity> findByAccountIdAndPayedAtIsNullAndExpiredFalse(Long accountId);
}
