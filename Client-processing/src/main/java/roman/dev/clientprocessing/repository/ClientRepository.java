package roman.dev.clientprocessing.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import roman.dev.clientprocessing.Entity.ClientEntity;

import java.util.Optional;

@Repository
public interface ClientRepository extends JpaRepository<ClientEntity, Long> {

    @Query("SELECT MAX(c.clientId) FROM ClientEntity c WHERE c.clientId LIKE :pattern")
    Optional<String> findMaxClientIdByPattern(@Param("pattern") String pattern);

    Optional<ClientEntity> findByClientId(String clientId);
}
