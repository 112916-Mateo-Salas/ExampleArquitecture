package ar.com.hexagonalexample.Hexagonal.Infrastructure.database.h2.repository;

import ar.com.hexagonalexample.Hexagonal.Infrastructure.database.h2.entity.ProducEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ProductJpaRepository extends JpaRepository<ProducEntity, UUID> {

    ProducEntity findByProductId(String productId);
}
