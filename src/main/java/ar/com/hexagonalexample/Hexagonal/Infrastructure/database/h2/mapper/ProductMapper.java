package ar.com.hexagonalexample.Hexagonal.Infrastructure.database.h2.mapper;

import ar.com.hexagonalexample.Hexagonal.Domain.Model.Product;
import ar.com.hexagonalexample.Hexagonal.Infrastructure.database.h2.entity.ProducEntity;

public class ProductMapper {

    public static Product fromProductEntityToProduct(ProducEntity productEntity) {
        return new Product(
                productEntity.getProductId(),
                productEntity.getName(),
                productEntity.getDescription(),
                productEntity.getPrice(),
                productEntity.getCurrency()
        );

    }
}
