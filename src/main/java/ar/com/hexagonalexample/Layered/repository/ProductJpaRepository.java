package ar.com.hexagonalexample.Layered.repository;

import ar.com.hexagonalexample.Layered.entity.ProductEntityL;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;
@Repository("layeredProductJpaRepository")// Esta etiqueta es necesaria para que no exista conflictos con el otro repository de hexagonal
public interface ProductJpaRepository extends JpaRepository<ProductEntityL, UUID> {
    Optional<ProductEntityL> findByProductId(String productId);
}
