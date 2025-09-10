package ar.com.hexagonalexample.Hexagonal.Infrastructure.rest.controller;

import ar.com.hexagonalexample.Hexagonal.Domain.Model.Product;
import ar.com.hexagonalexample.Hexagonal.Infrastructure.rest.mapper.ProductDtoMapper;
import ar.com.hexagonalexample.Hexagonal.Aplication.useCase.IBuscarProductosInteractor;
import ar.com.hexagonalexample.common.ProductDto;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/hexagonal/products")
public class ProductRestController {

    private final IBuscarProductosInteractor productoInteractor;

    @GetMapping("/{productId}")
    public ProductDto findProductByProductId(@PathVariable String productId){
       Product product =  productoInteractor.BuscarProductoByProuductId(productId);
       return ProductDtoMapper.fromProductToProductDto(product);
    }
}
