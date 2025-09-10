package ar.com.hexagonalexample.Hexagonal.Infrastructure.database.h2.adapter;

import ar.com.hexagonalexample.Hexagonal.Domain.Model.Product;
import ar.com.hexagonalexample.Hexagonal.Domain.Repositories.ProductRepositoryPort;
import ar.com.hexagonalexample.Hexagonal.Infrastructure.database.h2.entity.ProducEntity;
import ar.com.hexagonalexample.Hexagonal.Infrastructure.database.h2.mapper.ProductMapper;
import ar.com.hexagonalexample.Hexagonal.Infrastructure.database.h2.repository.ProductJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class ProductRepositryAdapter implements ProductRepositoryPort {

    private final ProductJpaRepository productJpaRepository;


    @Override
    public Product findProductByProductId(String productId) {
        ProducEntity productEntity = productJpaRepository.findByProductId(productId);

        return ProductMapper.fromProductEntityToProduct(productEntity);
    }
}
