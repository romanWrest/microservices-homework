package roman.dev.clientprocessing.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import roman.dev.clientprocessing.Entity.ClientProductEntity;

import java.util.Arrays;
import java.util.List;

@Repository
public interface ClientProductRepository extends JpaRepository<ClientProductEntity, Long> {
    List<ClientProductEntity> findByClientId(Long aLong);
}
