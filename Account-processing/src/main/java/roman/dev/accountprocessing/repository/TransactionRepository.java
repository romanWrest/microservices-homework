package roman.dev.accountprocessing.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import roman.dev.accountprocessing.Entity.TransactionEntity;

import java.time.LocalDateTime;

@Repository
public interface TransactionRepository extends JpaRepository<TransactionEntity, Long> {
    long countByCardIdAndTimestampAfter(String cardId, LocalDateTime startTime);
}
