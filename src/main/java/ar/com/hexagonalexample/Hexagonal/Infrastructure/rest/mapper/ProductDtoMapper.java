package ar.com.hexagonalexample.Hexagonal.Infrastructure.rest.mapper;

import ar.com.hexagonalexample.Hexagonal.Domain.Model.Product;
import ar.com.hexagonalexample.common.ProductDto;

public class ProductDtoMapper {

    public static ProductDto fromProductToProductDto(Product product) {
        return new ProductDto(
                product.getProductId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getCurrency()
        );
    }

}
