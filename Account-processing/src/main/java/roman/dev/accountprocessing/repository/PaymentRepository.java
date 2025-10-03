package roman.dev.accountprocessing.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import roman.dev.accountprocessing.Entity.PaymentEntity;

import java.awt.event.PaintEvent;

@Repository
public interface PaymentRepository extends JpaRepository<PaymentEntity, Long> {
}
