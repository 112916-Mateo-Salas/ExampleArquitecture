package ar.com.hexagonalexample.Layered.service;

import ar.com.hexagonalexample.Layered.entity.ProductEntityL;
import ar.com.hexagonalexample.Layered.mapper.ProductMaper;
import ar.com.hexagonalexample.Layered.repository.ProductJpaRepository;
import ar.com.hexagonalexample.common.ProductDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class ProductServiceImpl implements ProductService{

    private final ProductJpaRepository productJpaRepository;

    @Override
    public ProductDto getProductById(String productId) {
        Optional<ProductEntityL> optionalProductEntity = productJpaRepository.findByProductId(productId);

        return optionalProductEntity
                .map(ProductMaper::fromEntityToDto)
                .orElseThrow(() -> new NoSuchElementException("Product not found")); //

    }
}
