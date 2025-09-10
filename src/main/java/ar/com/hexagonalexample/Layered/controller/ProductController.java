package ar.com.hexagonalexample.Layered.controller;

import ar.com.hexagonalexample.Layered.service.ProductService;
import ar.com.hexagonalexample.common.ProductDto;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RequestMapping("/layer/products")
@RestController
public class ProductController {
    private final ProductService productService;

    @GetMapping("/{productId}")
    public ProductDto getProductByProductId(@PathVariable String productId) {
        return productService.getProductById(productId);
    }

}
