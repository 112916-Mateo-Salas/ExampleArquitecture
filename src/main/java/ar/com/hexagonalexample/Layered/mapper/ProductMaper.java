package ar.com.hexagonalexample.Layered.mapper;

import ar.com.hexagonalexample.Layered.entity.ProductEntityL;
import ar.com.hexagonalexample.common.ProductDto;

public class ProductMaper {
    public static ProductDto fromEntityToDto(ProductEntityL productEntity) {
        return new ProductDto(
                productEntity.getProductId(),
                productEntity.getName(),
                productEntity.getDescription(),
                productEntity.getPrice(),
                productEntity.getCurrency());
    }

}
