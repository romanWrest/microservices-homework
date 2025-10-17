package roman.dev.accountprocessing.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import roman.dev.accountprocessing.Entity.CardEntity;

@Repository
public interface CardRepository extends JpaRepository<CardEntity, Long> {
}
