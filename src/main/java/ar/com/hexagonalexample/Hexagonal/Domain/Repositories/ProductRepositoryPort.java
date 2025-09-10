package ar.com.hexagonalexample.Hexagonal.Domain.Repositories;

import ar.com.hexagonalexample.Hexagonal.Domain.Model.Product;

public interface ProductRepositoryPort {
    Product findProductByProductId(String productId);
}
