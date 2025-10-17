package roman.dev.creditprocessing.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import roman.dev.creditprocessing.Entity.PaymentRegistryEntity;

import java.util.List;

public interface PaymentRegistryRepository extends JpaRepository<PaymentRegistryEntity, Long> {
    List<PaymentRegistryEntity> findByClientIdAndProductIdIn(Long clientId, List<String> ipo);

    <R> boolean existsByProductRegistryIdInAndExpiredTrue(List<R> list);
}
