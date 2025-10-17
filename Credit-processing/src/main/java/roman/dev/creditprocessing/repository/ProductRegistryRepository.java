package roman.dev.creditprocessing.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import roman.dev.creditprocessing.Entity.ProductRegistryEntity;

public interface ProductRegistryRepository extends JpaRepository<ProductRegistryEntity, Long> {

}
