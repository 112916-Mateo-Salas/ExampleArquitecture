package ar.com.hexagonalexample.Hexagonal.Aplication.useCase;

import ar.com.hexagonalexample.Hexagonal.Domain.Model.Product;


public interface IBuscarProductosInteractor {
    Product BuscarProductoByProuductId(String productId);
}
